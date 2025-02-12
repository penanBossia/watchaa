package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import fr.mediametrie.panel.transverse.pivotpanel.requester.external.dto.RDMVariable;
import fr.mediametrie.panel.transverse.pivotpanel.translator.external.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.external.dto.VariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.handler.TranslationHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

import static fr.mediametrie.panel.transverse.pivotpanel.translator.internal.configuration.ModuleConstants.GPAN;
import static fr.mediametrie.panel.transverse.pivotpanel.translator.internal.configuration.ModuleConstants.SALESFORCE;

@Component
@RequiredArgsConstructor
public class BuildPivotsStep extends TranslationHandler<TranslationContext> {

    @Override
    public boolean process(TranslationContext context) {
        Map<String, List<PivotDto>> result = context.getResult();
        List<String[]> rows = context.getCsvFile().rows();
        String[] headers = context.getCsvFile().headers();
        Map<String, RDMVariable> variableMap = context.getVariableMap();

        rows.forEach(values -> {
            String idPaneliste = values[0];

            PivotDto gpanPivotDto = new PivotDto(idPaneliste, new ArrayList<>());
            PivotDto sfPivotDto = new PivotDto(idPaneliste, new ArrayList<>());

            IntStream.range(1, headers.length).forEach(j -> {
                String variableName = headers[j];
                String variableValue = values[j];

                VariableDto variableDto = new VariableDto(variableName, variableValue);

                RDMVariable dataDictionary = variableMap.get(variableName);
                if (dataDictionary == null) return;

                switch (dataDictionary.getDestination()) {
                    case GPAN -> gpanPivotDto.addVariable(variableDto);
                    case SALESFORCE -> sfPivotDto.addVariable(variableDto);
                }
            });

            if (!gpanPivotDto.getVariablesFoyer().isEmpty()) {
                result.get(GPAN).add(gpanPivotDto);
            }
            if (!sfPivotDto.getVariablesFoyer().isEmpty()) {
                result.get(SALESFORCE).add(sfPivotDto);
            }
        });

        return handleNext(context);
    }
}