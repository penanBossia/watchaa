package fr.mediametrie.panel.transverse.pivotpanel.translator;

import com.tngtech.archunit.thirdparty.com.google.common.collect.Lists;
import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Chainable;
import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ResponseDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.TranslationService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import static fr.mediametrie.panel.transverse.pivotpanel.TestUtils.chainBuilder;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;

public class TranslationServiceTest {

    final Handler<TranslationContext> handler = Mockito.mock(Handler.class);
    private final Chainable<TranslationContext> translationChain = chainBuilder(Lists.newArrayList(handler));

    final TranslationService translationService = new TranslationService(translationChain);

    @Test
    void itShouldTranslateFile() {
        String source = "CATI1";
        Mockito.when(handler.process(any(TranslationContext.class))).thenReturn(true);
        MultipartFile file = new MockMultipartFile("file", "test.csv", "text/csv", "test".getBytes());
        ResponseDto response = translationService.translate(file, source);

        assertThat(response.getControlDtoList()).isEmpty();
        Mockito.verify(handler).process(any(TranslationContext.class));
    }
}
