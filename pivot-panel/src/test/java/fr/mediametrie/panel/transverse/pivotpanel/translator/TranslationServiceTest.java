package fr.mediametrie.panel.transverse.pivotpanel.translator;

import com.tngtech.archunit.thirdparty.com.google.common.collect.Lists;
import fr.mediametrie.panel.transverse.pivotpanel.TestUtils;
import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Chainable;
import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ResponseDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.TypeSystem;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.SystemTranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.TranslationService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

import static fr.mediametrie.panel.transverse.pivotpanel.TestUtils.chainBuilder;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;

public class TranslationServiceTest {

    final Handler<TranslationContext> handler = Mockito.mock(Handler.class);
    final Handler<SystemTranslationContext> systemHandler = Mockito.mock(Handler.class);
    private final Chainable<TranslationContext> translationChain = chainBuilder(Lists.newArrayList(handler));
    private final Chainable<SystemTranslationContext> systemTranslationChain = chainBuilder(Lists.newArrayList(systemHandler));

    final TranslationService translationService = new TranslationService(translationChain, systemTranslationChain);

    @Test
    void itShouldTranslateFile() {
        String source = "CATI1";
        Mockito.when(handler.process(any(TranslationContext.class))).thenReturn(true);
        MultipartFile file = new MockMultipartFile("file", "test.csv", "text/csv", "test".getBytes());
        ResponseDto response = translationService.translate(file, source);

        assertThat(response.getControlDtoList()).isEmpty();
        Mockito.verify(handler).process(any(TranslationContext.class));
    }

    @Test
    void itShouldTranslateSourcePivots() {
        // given
        ArgumentCaptor<SystemTranslationContext> captor = ArgumentCaptor.forClass(SystemTranslationContext.class);
        Mockito.when(systemHandler.process(any(SystemTranslationContext.class))).then(
                it -> {
                    final SystemTranslationContext request = (SystemTranslationContext) it.getArguments()[0];
                    final PivotDto pivotDto = TestUtils.buildPivot();
                    request.setTargetPivots(List.of(pivotDto));
                    return true;
                });

        // when
        final List<PivotDto> response = translationService.systemTranslate(new ArrayList<>(), TypeSystem.ANIMATION, TypeSystem.GFR);

        // then
        Mockito.verify(systemHandler).process(captor.capture());
        SystemTranslationContext capturedContext = captor.getValue();
        assertThat(capturedContext.getSourcePivots()).isEmpty();
        assertThat(capturedContext.getSourceSystem()).isEqualTo(TypeSystem.ANIMATION);
        assertThat(capturedContext.getTargetSystem()).isEqualTo(TypeSystem.GFR);

        Assertions.assertNotNull(response);
        assertThat(response).hasSize(1);
        PivotDto targetPivotDto = response.getFirst();
        Assertions.assertEquals("idSF", targetPivotDto.getIdFoyerSF());
    }
}
