package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.recode.Recode;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.recode.RecodeFactory;
import org.apache.logging.log4j.util.Strings;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;

import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.*;

@Order(20)
@Component
public class BuildCatiIndividualsStep implements Handler<TranslationContext> {

    final static Pattern PATTERN = Pattern.compile(".*(\\d)$");

    @Override public boolean process(TranslationContext request) {

        String source = request.getSource();
        if(!FILE_LABEL_CATI1.equals(source)) {
            return false;
        }
        Map<String, RDMVariableDto> variableMap = request.getVariableMap();
        Map<String, Map<String,String>> dataMap = request.getDataMap();

        dataMap.keySet().forEach(idFoyer -> {

            PivotDto pivotDto = request.getPivotDtoList().stream()
                    .filter(pivotDto1 -> idFoyer.equals(pivotDto1.getIdFoyer()))
                    .findFirst().orElse(null);
            if(Objects.nonNull(pivotDto)) {

                fillNumbredIndividualsData(pivotDto, dataMap.get(idFoyer), variableMap);

            }

        });

        return false;
    }

    private PivotDto fillNumbredIndividualsData(PivotDto pivotDto, Map<String, String> foyerData, Map<String, RDMVariableDto> variableMap){
        for (String columName : foyerData.keySet()) {

            if (Objects.isNull(variableMap.get(columName)) && PATTERN.matcher(columName).matches()) {
                final int index = Integer.parseInt(String.valueOf(columName.charAt(columName.length() - 1)));
                final String childPropertyName = columName.substring(0, columName.length() - 1);

                if(index <= pivotDto.getIndividus().size()){
                    PivotDto.PivotIndividuDto individu = pivotDto.getIndividus().get(index-1);
                    final String label = variableMap.get(childPropertyName).getTargetLabel();
                    final String destination = variableMap.get(childPropertyName).getTargetSystem();

                    final String table = variableMap.get(childPropertyName).getTargetEntityType();
                    String propertyValue = foyerData.get(columName);
                    Recode recode = variableMap.get(childPropertyName).getRecodeType() != null ? RecodeFactory.getRecode(variableMap.get(childPropertyName).getRecodeType()) : null;
                    if(Strings.isNotBlank(propertyValue)){
                        if(recode != null) {
                            propertyValue = recode.recode(propertyValue, variableMap.get(childPropertyName).getModalityDtoList());
                        }
                        final PivotDto.Variable variable = new PivotDto.Variable(label, propertyValue, table, destination);
                        individu.getVariables().add(variable);
                    }
                }

            }

        }
        return pivotDto;
    }
}
