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

import java.util.Map;
import java.util.Objects;
import java.util.regex.Matcher;

import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.FILE_LABEL_CATI1;
import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.NUMBERED_VARIABLE_PATTERN;

@Order(40)
@Component
public class BuildCatiIndividualsStep implements Handler<TranslationContext> {

    @Override
    public boolean process(TranslationContext request) {

        String source = request.getSource();
        if (!FILE_LABEL_CATI1.equals(source)) {
            return false;
        }
        Map<String, RDMVariableDto> variableMap = request.getVariableMap();
        Map<String, Map<String, String>> dataMap = request.getDataMap();

        dataMap.keySet().forEach(idFoyer -> {

            PivotDto pivotDto = request.getPivotDtoList().stream()
                    .filter(pivotDto1 -> idFoyer.equals(pivotDto1.getIdFoyer()))
                    .findFirst().orElse(null);
            if (Objects.nonNull(pivotDto)) {

                fillNumberedIndividualsData(pivotDto, dataMap.get(idFoyer), variableMap);
            }
        });

        return false;
    }

    private void fillNumberedIndividualsData(PivotDto pivotDto, Map<String,
            String> foyerData, Map<String, RDMVariableDto> variableMap) {

        foyerData.keySet().forEach(columnName -> {
            Matcher matcher = NUMBERED_VARIABLE_PATTERN.matcher(columnName);
            if (!matcher.matches()) {
                return;
            }

            // dernier caractère = index
            int index = Integer.parseInt(matcher.group(2));
            if (index <= 0 || index > pivotDto.getIndividus().size()) {
                return;
            }

            String childPropertyName = matcher.group(1);
            RDMVariableDto varDto = variableMap.get(childPropertyName);
            if (varDto == null) {
                return;
            }

            String propertyValue = foyerData.get(columnName);
            if (Strings.isBlank(propertyValue)) {
                return;
            }

            if (varDto.getRecodeType() != null) {
                Recode recode = RecodeFactory.getRecode(varDto.getRecodeType());
                propertyValue = recode.recode(propertyValue, varDto.getModalityDtoList());
            }

            PivotDto.PivotIndividuDto individu = pivotDto.getIndividus().get(index - 1);
            individu.getVariables().add(new PivotDto.Variable(
                    varDto.getTargetLabel(),
                    propertyValue,
                    varDto.getTargetEntityType(),
                    varDto.getTargetSystem()
            ));
        });

    }
}
