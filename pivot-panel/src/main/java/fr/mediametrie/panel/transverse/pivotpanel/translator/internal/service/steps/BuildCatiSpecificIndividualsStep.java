package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.recode.Recode;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.recode.RecodeFactory;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.util.Strings;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;

import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.FILE_LABEL_CATI1;
import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.PDR_COLUMN;
import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.REP_COLUMN;

@Component
@Order(30)
public class BuildCatiSpecificIndividualsStep implements Handler<TranslationContext> {

    final static Pattern PDR_PATTERN = Pattern.compile(".+PDR$");
    final static Pattern REP_PATTERN = Pattern.compile(".+REP$");

    @Override public boolean process(TranslationContext request) {

        if(!StringUtils.equals(FILE_LABEL_CATI1, request.getSource())) {
            return false;
        }

        Map<String, RDMVariableDto> variableMap = request.getVariableMap();
        Map<String, Map<String, String>> dataMap = request.getDataMap();

        dataMap.keySet().forEach(idFoyer -> {
            Map<String, String> foyerData = dataMap.get(idFoyer);
            final Integer pdrIndex = Objects.nonNull(foyerData.get(PDR_COLUMN)) ? Integer.parseInt(foyerData.get(PDR_COLUMN)) : null;
            final Integer repIndex = Objects.nonNull(foyerData.get(REP_COLUMN)) ? Integer.parseInt(foyerData.get(REP_COLUMN)) : null;

            PivotDto pivotDto = request.getPivotDtoList().stream()
                    .filter(pivotDto1 -> idFoyer.equals(pivotDto1.getIdFoyer()))
                    .findFirst().orElse(null);

            if(Objects.nonNull(pivotDto)) {

                fillSpecificIndividualDatas(pivotDto, foyerData, variableMap, pdrIndex, PDR_PATTERN);

                fillSpecificIndividualDatas(pivotDto, foyerData, variableMap, repIndex, REP_PATTERN);

            }

        });

        return false;
    }

    private void fillSpecificIndividualDatas(PivotDto pivotDto, Map<String, String> foyerData,
            Map<String, RDMVariableDto> variableMap, Integer indIndex,Pattern pattern ){
        if(Objects.nonNull(indIndex)){
            for (String columName: foyerData.keySet()) {
                if (Objects.nonNull(variableMap.get(columName)) && pattern.matcher(columName).matches()) {
                    PivotDto.PivotIndividuDto individu = pivotDto.getIndividus().get(indIndex-1);
                    final String label = variableMap.get(columName).getTargetLabel();
                    final String destination = variableMap.get(columName).getTargetSystem();


                    final String table = variableMap.get(columName).getTargetEntityType();
                    String propertyValue = foyerData.get(columName);
                    Recode recode = variableMap.get(columName).getRecodeType() != null ? RecodeFactory.getRecode(variableMap.get(columName).getRecodeType()) : null;
                    if(Strings.isNotBlank(propertyValue)){
                        if(recode != null) {
                            propertyValue = recode.recode(propertyValue, variableMap.get(columName).getModalityDtoList());
                        }
                        final PivotDto.Variable variable = new PivotDto.Variable(label, propertyValue, table, destination);
                        individu.getVariables().add(variable);
                    }
                }
            }
        }
    }

}
