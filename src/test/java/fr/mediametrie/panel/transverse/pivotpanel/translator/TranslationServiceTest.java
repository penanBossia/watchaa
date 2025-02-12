package fr.mediametrie.panel.transverse.pivotpanel.translator;

import fr.mediametrie.panel.transverse.pivotpanel.translator.external.dto.ResponseDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.TranslationService;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.handler.TranslationHandler;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TranslationServiceTest {

    @Mock
    private TranslationHandler<TranslationContext> translationHandler;

    @InjectMocks
    private TranslationService translationService;

    @Test
    void testTranslate_Success() {
        String source = "CATI1";
        when(translationHandler.process(any(TranslationContext.class))).thenReturn(true);
        MultipartFile file = new MockMultipartFile("file", "test.csv", "text/csv", "test".getBytes());
        ResponseDto response = translationService.translate(file, source);

        assertThat(response.getControles()).isEmpty();
        verify(translationHandler, times(1)).process(any(TranslationContext.class));
    }

    @Test
    void testTranslate_Failure() {
        String source = "CATI1";
        when(translationHandler.process(any(TranslationContext.class))).thenReturn(false);
        MultipartFile file = new MockMultipartFile("file", "test.csv", "text/csv", "test".getBytes());
        ResponseDto response = translationService.translate(file, source);

        assertThat(response.getResult()).isNull();
        verify(translationHandler, times(1)).process(any(TranslationContext.class));
    }
}
