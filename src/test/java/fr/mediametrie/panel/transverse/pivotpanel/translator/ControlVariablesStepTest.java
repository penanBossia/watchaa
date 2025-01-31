package fr.mediametrie.panel.transverse.pivotpanel.translator;

import fr.mediametrie.panel.transverse.pivotpanel.translator.external.ExternalInterface;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.ControlVariablesStep;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ControlVariablesStepTest {

    @Mock
    private ExternalInterface externalService;

    @InjectMocks
    private ControlVariablesStep controlVariablesStep;

    @Test
    void testProcess_NoWarnings() {
        TranslationContext context = new TranslationContext();
        context.setHeaders(new String[]{"IDPANELISTE", "VAR1"});
        context.setVariableMap(Collections.singletonMap("VAR1", null));

        when(externalService.control(any(String[].class), anySet())).thenReturn(Collections.emptyList());

        boolean result = controlVariablesStep.process(context);

        assertTrue(result);
        assertTrue(context.getWarnings().isEmpty());
    }

    @Test
    void testProcess_WithWarnings() {
        TranslationContext context = new TranslationContext();
        context.setHeaders(new String[]{"IDPANELISTE", "VAR1"});
        context.setVariableMap(Collections.singletonMap("VAR1", null));

        when(externalService.control(any(String[].class), anySet()))
                .thenReturn(Collections.singletonList("VAR1"));

        boolean result = controlVariablesStep.process(context);

        assertTrue(result);
        assertTrue(context.getWarnings().contains("VAR1"));
    }
}
