package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.recode.Recode;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.recode.RecodeFactory;
import org.apache.commons.lang3.StringUtils;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.FILE_LABEL_CATI1;
import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.PDR_VARIABLE_PATTERN;
import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.REP_VARIABLE_PATTERN;
import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.PDR_COLUMN;
import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.REP_COLUMN;

@Component
@Order(50)
public class BuildCatiSpecificIndividualsStep implements Handler<TranslationContext> {

    @Override
    public boolean process(TranslationContext request) {

        if (!StringUtils.equals(FILE_LABEL_CATI1, request.getSource())) {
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

            if (Objects.nonNull(pivotDto)) {
                fillSpecificIndividualDatas(pivotDto, foyerData, variableMap, pdrIndex, PDR_VARIABLE_PATTERN);
                fillSpecificIndividualDatas(pivotDto, foyerData, variableMap, repIndex, REP_VARIABLE_PATTERN);
            }
        });

        return false;
    }

    private void fillSpecificIndividualDatas(PivotDto pivotDto, Map<String, String> foyerData,
                                             Map<String, RDMVariableDto> variableMap, Integer indIndex, Pattern pattern) {
        if (indIndex == null) {
            return;
        }

        PivotDto.PivotIndividuDto individu = pivotDto.getIndividus().get(indIndex - 1);


        foyerData.keySet().forEach(columnName -> {
            Matcher matcher = pattern.matcher(columnName);
            if (!matcher.matches()) {
                return;
            }

            String childPropertyName = matcher.group(1);
            RDMVariableDto varDto = variableMap.get(childPropertyName);
            if (varDto == null) {
                return;
            }

            String propertyValue = foyerData.get(columnName);
            if (varDto.getRecodeType() != null) {
                Recode recode = RecodeFactory.getRecode(varDto.getRecodeType());
                propertyValue = recode.recode(propertyValue, varDto.getModalityDtoList());
            }

            PivotDto.Variable variable = new PivotDto.Variable(
                    varDto.getTargetLabel(),
                    propertyValue,
                    varDto.getTargetEntityType(),
                    varDto.getTargetSystem()
            );
            individu.getVariables().add(variable);
        });
    }
}
