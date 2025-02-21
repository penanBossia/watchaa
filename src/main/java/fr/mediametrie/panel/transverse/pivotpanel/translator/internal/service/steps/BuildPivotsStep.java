package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotPropertyDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.recode.Recode;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.recode.RecodeFactory;
import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.util.Strings;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@Slf4j
@Order(30)
@Component
public class BuildPivotsStep implements Handler<TranslationContext> {

    @Value("${pivot.household-sources}")
    private String householdSources;

    @Override
    public boolean process(TranslationContext context) {
        List<String[]> rows = context.getCsvFileDto().rows();
        String[] headers = context.getCsvFileDto().headers();
        Map<String, RDMVariableDto> variableMap = context.getVariableMap();

        rows.forEach(row -> {
            final String id = row[0];
            final int childrenCount = getChildrenCount(context.getSource(), row[1]);

            final PivotDto pivotDto = new PivotDto(id, childrenCount);

            for (int i = 1; i < headers.length; i++) {
                final String propertyName = headers[i];

                if (Objects.nonNull(variableMap.get(propertyName))) {
                    final String destination = variableMap.get(propertyName).getDestination();
                    String propertyValue = row[i];
                    final String type = variableMap.get(propertyName).getEntityType();
                    Recode recode = variableMap.get(propertyName).getRecodeType() != null ? RecodeFactory.getRecode(variableMap.get(propertyName).getRecodeType()) : null;

                    if (Strings.isNotBlank(propertyValue)) {
                        if (recode != null){
                            propertyValue = recode.recode(propertyValue, variableMap.get(propertyName).getSource()
                                    .getModalityDtoList());
                        }
                        final PivotPropertyDto pivotPropertyDto = new PivotPropertyDto(propertyValue, destination, type);
                        pivotDto.getProperties().put(propertyName, pivotPropertyDto);
                    }
                }
            }
            context.getPivotDtoList().add(pivotDto);
        });

        return false;
    }

    private int getChildrenCount(String source, String countColumnName) {
        int count = 0;
        if (Objects.nonNull(householdSources)) {
            final List<String> sources = List.of(householdSources.split(","));
            count = sources.contains(source) ? Integer.parseInt(countColumnName) : 0;
        }
        return count;
    }
}
