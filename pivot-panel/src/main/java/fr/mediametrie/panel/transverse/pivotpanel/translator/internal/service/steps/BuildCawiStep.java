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

import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.*;

@Component
@Order(40)
public class BuildCawiStep implements Handler<TranslationContext> {

    @Override public boolean process(TranslationContext request) {

        if(!StringUtils.equals(request.getSource(), FILE_LABEL_CAWI2)) {
            return false;
        }

        List<String[]> rows = request.getCsvFileDto().rows();
        String[] headers = request.getCsvFileDto().headers();
        Map<String, RDMVariableDto> variableMap = request.getVariableMap();

        rows.forEach(row -> {
            String idIndividuSF = row[0];

            PivotDto pivotDto = initPivotDto(idIndividuSF);

            fillData(row, headers, pivotDto, variableMap);

            request.getPivotDtoList().add(pivotDto);

        });

        return false;
    }

    private PivotDto initPivotDto(String idIndividuSF) {
        PivotDto pivotDto = new PivotDto();
        PivotDto.PivotIndividuDto individuDto = new PivotDto.PivotIndividuDto();
        individuDto.setIdIndividuSF(idIndividuSF);
        pivotDto.setIndividus(List.of(individuDto));
        return pivotDto;
    }

    private void fillData(String[] row, String[] headers, PivotDto pivotDto, Map<String, RDMVariableDto> variableMap) {
        for(int i = 0; i < headers.length; i++){
            String columName = headers[i];
            if(Objects.nonNull(variableMap.get(columName)) && List.of(ENTITY_FOYER, ENTITY_INDIVIDU)
                    .contains(variableMap.get(columName).getSourceEntityType())) {
                String entityType = variableMap.get(columName).getSourceEntityType();
                String propertyValue = row[i];
                Recode recode = variableMap.get(columName).getRecodeType() != null ? RecodeFactory.getRecode(variableMap.get(columName).getRecodeType()) : null;
                if(Strings.isNotBlank(propertyValue) ){
                    if(recode != null) {
                        propertyValue = recode.recode(propertyValue, variableMap.get(columName).getModalityDtoList());
                    }
                        PivotDto.Variable variable =
                                new PivotDto.Variable(variableMap.get(columName).getTargetLabel(), propertyValue,
                                        variableMap.get(columName).getTargetEntityType(), variableMap.get(columName).getTargetSystem());
                        if(StringUtils.equals(entityType, ENTITY_FOYER)){
                            pivotDto.getVariables().add(variable);
                        }else {
                            pivotDto.getIndividus().getFirst().getVariables().add(variable);
                        }

                }
            }
        }
    }

}
