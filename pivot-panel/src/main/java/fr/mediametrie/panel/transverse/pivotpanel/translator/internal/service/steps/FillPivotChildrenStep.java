package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotPropertyDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import org.apache.logging.log4j.util.Strings;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;

@Order(40)
@Component
public class FillPivotChildrenStep implements Handler<TranslationContext> {

    final static Pattern PATTERN = Pattern.compile(".*(\\d)$");

    @Override
    public boolean process(TranslationContext context) {

        List<String[]> rows = context.getCsvFileDto().rows();
        String[] headers = context.getCsvFileDto().headers();
        Map<String, RDMVariableDto> variableMap = context.getVariableMap();

        for (int i = 0; i < rows.size(); i++) {
            final String[] row = rows.get(i);
            final PivotDto pivotDto = context.getPivotDtoList().get(i);

            if (!pivotDto.getChildren().isEmpty()) {
                updateChildren(headers, variableMap, pivotDto, row);
            }
        }
        return false;
    }

    private static void updateChildren(String[] headers, Map<String, RDMVariableDto> variableMap, PivotDto pivotDto, String[] row) {
        for (int j = 1; j < headers.length; j++) {
            final String propertyName = headers[j];

            if (Objects.isNull(variableMap.get(propertyName)) && PATTERN.matcher(propertyName).matches()) {
                final int index = Integer.parseInt(String.valueOf(propertyName.charAt(propertyName.length() - 1)));
                final String childPropertyName = propertyName.substring(0, propertyName.length() - 1);
                final String type = variableMap.get(childPropertyName).getSourceEntityType();

                if (index <= pivotDto.getChildren().size()) {
                    PivotDto child = pivotDto.getChildren().get(index - 1);
                    final String targetSystem = variableMap.get(childPropertyName).getTargetSystem();
                    final String propertyValue = row[j];

                    if (Strings.isNotBlank(propertyValue)) {
                        final PivotPropertyDto pivotPropertyDto = new PivotPropertyDto(propertyValue, targetSystem, type);
                        child.getProperties().put(childPropertyName, pivotPropertyDto);
                    }
                }
            }
        }
    }
}