package fr.mediametrie.panel.transverse.pivotpanel.translator;

import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.ValidateHeadersStep;
import org.apache.commons.collections.ListUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class ValidateHeadersStepTest {

    @InjectMocks
    private ValidateHeadersStep validateHeadersStep;

    @Test
    void testProcess_ValidHeaders() {
        TranslationContext context = new TranslationContext();

        List<String[]> rows = Arrays.asList(
                new String[]{"IDPANELISTE", "VAR1", "VAR2"},
                new String[]{"1", "value1", "value2"},
                new String[]{"2", "value3", "value4"}
        );
        context.setRows(rows);

        boolean result = validateHeadersStep.process(context);

        assertTrue(result);
        assertEquals("IDPANELISTE", context.getHeaders()[0]);
    }

    @Test
    void testProcess_InvalidHeaders() {
        TranslationContext context = new TranslationContext();
        List<String[]> rows = Arrays.asList(
                new String[]{"INVALID_COL", "VAR1", "VAR2"},
                new String[]{"1", "value1", "value2"},
                new String[]{"2", "value3", "value4"}
        );
        context.setRows(rows);

        assertThrows(IllegalArgumentException.class, () -> validateHeadersStep.process(context));
    }
}
