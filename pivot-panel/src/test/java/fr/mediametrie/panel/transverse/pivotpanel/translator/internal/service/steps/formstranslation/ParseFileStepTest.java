package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.formstranslation;


import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ParseFileStepTest {

    @InjectMocks
    private ParseFileStep parseFileStep;

    @Mock
    private TranslationContext translationContext;

    @Test
    public void testProcess() {
        MockMultipartFile file = new MockMultipartFile("file", "test.csv", "text/csv", "test".getBytes());
        when(translationContext.getFile()).thenReturn(file);
        assertThrows(RuntimeException.class, () -> parseFileStep.process(translationContext));
    }

    @Test
    public void testProcessWithEmptyFile() {
        MockMultipartFile file = new MockMultipartFile("file", "test.csv", "text/csv", new byte[0]);
        when(translationContext.getFile()).thenReturn(file);
        assertThrows(RuntimeException.class, () -> parseFileStep.process(translationContext));
    }

    @Test
    public void testProcessWithNullFile() {
        when(translationContext.getFile()).thenReturn(null);
        assertThrows(RuntimeException.class, () -> parseFileStep.process(translationContext));
    }

    @Test
    public void testProcessWithNullContext() {
        assertThrows(RuntimeException.class, () -> parseFileStep.process(null));
    }

    @Test
    public void testProcessWithNullContextAndNullFile() {
        assertThrows(RuntimeException.class, () -> parseFileStep.process(null));
    }

    @Test
    public void testProcessWithEmptyContextAndNullFile() {
        TranslationContext context = new TranslationContext();
        assertThrows(RuntimeException.class, () -> parseFileStep.process(context));    }
}
