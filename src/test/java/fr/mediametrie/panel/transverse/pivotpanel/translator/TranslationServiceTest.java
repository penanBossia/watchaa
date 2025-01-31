package fr.mediametrie.panel.transverse.pivotpanel.translator;

import fr.mediametrie.panel.transverse.pivotpanel.translator.external.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.external.dto.ResponseDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.external.dto.VariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.TranslationService;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.handler.TranslationHandler;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TranslationServiceTest {

    @Mock
    private TranslationHandler<TranslationContext> translationHandler;

    @Mock
    private MultipartFile file;

    @InjectMocks
    private TranslationService translationService;

    @Test
    void testTranslate_Success() {
        String source = "CATI1";
        when(translationHandler.process(any(TranslationContext.class))).thenReturn(true);

        ResponseDto response = translationService.translate(file, source);

        assertThat(response.getWarnings()).isEmpty();
        verify(translationHandler, times(1)).process(any(TranslationContext.class));
    }

    @Test
    void testTranslate_Failure() {
        String source = "CATI1";
        when(translationHandler.process(any(TranslationContext.class))).thenReturn(false);

        ResponseDto response = translationService.translate(file, source);

        assertThat(response.getResult()).isNull();
        verify(translationHandler, times(1)).process(any(TranslationContext.class));
    }

}
