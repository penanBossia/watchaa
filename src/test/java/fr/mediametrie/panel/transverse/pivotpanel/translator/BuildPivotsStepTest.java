package fr.mediametrie.panel.transverse.pivotpanel.translator;

import fr.mediametrie.panel.transverse.pivotpanel.requester.external.dto.RDMVariable;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.BuildPivotsStep;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(MockitoExtension.class)
public class BuildPivotsStepTest {

    @InjectMocks
    private BuildPivotsStep buildPivotsStep;

    @Test
    void testProcess_BuildPivots() {
        TranslationContext context = new TranslationContext();
        context.setRows(List.of(
                new String[]{"IDPANELISTE", "VAR1", "VAR2"},
                new String[]{"1", "value1", "value2"}
        ));
        context.setHeaders(new String[]{"IDPANELISTE", "VAR1", "VAR2"});
        context.setVariableMap(Map.of(
                "VAR1", RDMVariable.builder().destination("GPAN").build(),
                "VAR2", RDMVariable.builder().destination("SF").build()
        ));
        context.setResult(new HashMap<>(Map.of(
                "GPAN", new ArrayList<>(),
                "SF", new ArrayList<>()
        )));

        boolean result = buildPivotsStep.process(context);

        assertTrue(result);
        assertEquals(1, context.getResult().get("GPAN").size());
        assertEquals(1, context.getResult().get("SF").size());
    }

    @Test
    void testProcess_BuildPivotsWithEmptyRows() {
        TranslationContext context = new TranslationContext();
        context.setRows(new ArrayList<>());
        context.setHeaders(new String[]{"IDPANELISTE", "VAR1", "VAR2"});
        context.setVariableMap(Map.of(
                "VAR1", RDMVariable.builder().destination("GPAN").build(),
                "VAR2", RDMVariable.builder().destination("SF").build()
        ));
        context.setResult(new HashMap<>(Map.of(
                "GPAN", new ArrayList<>(),
                "SF", new ArrayList<>()
        )));

        boolean result = buildPivotsStep.process(context);

        assertTrue(result);
        assertTrue(context.getResult().get("GPAN").isEmpty());
        assertTrue(context.getResult().get("SF").isEmpty());
    }
}