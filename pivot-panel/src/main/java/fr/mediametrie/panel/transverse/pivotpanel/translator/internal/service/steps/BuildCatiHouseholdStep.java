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

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.ENTITY_FOYER;
import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.FILE_LABEL_CATI;

@Component
@Order(30)
public class BuildCatiHouseholdStep implements Handler<TranslationContext> {

    @Override
    public boolean process(TranslationContext request) {

        String source = request.getSource();
        if (!FILE_LABEL_CATI.equals(source)) {
            return false;
        }
        List<String[]> rows = request.getCsvFileDto().rows();
        String[] headers = request.getCsvFileDto().headers();
        Map<String, RDMVariableDto> variableMap = request.getVariableMap();
        Map<String, Map<String, String>> dataMap = filterEmptyColumns(headers, rows);

        dataMap.keySet().forEach(idFoyer -> {
            final int individusCount = Integer.parseInt(dataMap.get(idFoyer).get("NPF"));
            Map<String, String> foyerData = dataMap.get(idFoyer);
            PivotDto pivotDto = initPivot(idFoyer, individusCount);

            fillHouseholdData(pivotDto, foyerData, variableMap);

            request.getPivotDtoList().add(pivotDto);
        });
        request.setDataMap(dataMap);
        return false;
    }

    private Map<String, Map<String, String>> filterEmptyColumns(String[] headers, List<String[]> rows) {
        Map<String, Map<String, String>> columnMap = new HashMap<>();
        rows.stream()
                .filter(row -> Strings.isNotBlank(row[0]))
                .forEach(row -> {
                    final String idFoyer = row[0];
                    Map<String, String> variablesMap = new HashMap<>();
                    for (int i = 0; i < headers.length - 1; i++) {
                        if (Objects.nonNull(row[i]) && Strings.isNotBlank(row[i])) {
                            variablesMap.put(headers[i], row[i]);
                        }
                    }
                    columnMap.put(idFoyer, variablesMap);
                });
        return columnMap;
    }

    private PivotDto initPivot(String idFoyer, int individualCount) {
        PivotDto pivotDto = new PivotDto();
        pivotDto.setIdFoyer(idFoyer);
        List<PivotDto.PivotIndividuDto> individus = IntStream.range(0, individualCount)
                .mapToObj(i -> new PivotDto.PivotIndividuDto())
                .collect(Collectors.toList());

        pivotDto.setIndividus(individus);
        return pivotDto;
    }

    private void fillHouseholdData(PivotDto pivotDto, Map<String, String> foyerData, Map<String, RDMVariableDto> variableMap) {
        for (String columnName : foyerData.keySet()) {

            if (Objects.nonNull(variableMap.get(columnName)) && variableMap.get(columnName).getSourceEntityType().equals(ENTITY_FOYER)) {
                String propertyValue = foyerData.get(columnName);
                Recode recode = variableMap.get(columnName).getRecodeType() != null ? RecodeFactory.getRecode(variableMap.get(columnName).getRecodeType()) : null;
                if (Strings.isNotBlank(propertyValue)) {
                    if (recode != null) {
                        propertyValue = recode.recode(propertyValue, variableMap.get(columnName).getModalityDtoList());
                    }
                    PivotDto.Variable variable =
                            new PivotDto.Variable(variableMap.get(columnName).getTargetLabel(), propertyValue,
                                    variableMap.get(columnName).getTargetEntityType(), variableMap.get(columnName).getTargetSystem());
                    pivotDto.getVariables().add(variable);
                }
            }
        }
    }
}
