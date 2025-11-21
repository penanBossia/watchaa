package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.tngtech.archunit.thirdparty.com.google.common.collect.Lists;
import fr.mediametrie.panel.transverse.pivotpanel.TestUtils;
import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Chainable;
import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ResponseDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.TypeSystem;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.SystemTranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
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
    void itShouldFormTranslateFile() {
        String source = "CATI1";
        Mockito.when(handler.process(any(TranslationContext.class))).thenReturn(true);
        MultipartFile file = new MockMultipartFile("file", "test.csv", "text/csv", "test".getBytes());
        ResponseDto response = translationService.formTranslate(file, source);

        assertThat(response.getControlDtoList()).isEmpty();
        Mockito.verify(handler).process(any(TranslationContext.class));
    }

    @Test
    void itShouldFormTranslateSourcePivots() {
        // given
        ArgumentCaptor<SystemTranslationContext> captor = ArgumentCaptor.forClass(SystemTranslationContext.class);
        Mockito.when(systemHandler.process(any(SystemTranslationContext.class))).then(
                it -> {
                    final SystemTranslationContext request = (SystemTranslationContext) it.getArguments()[0];
                    final List<PivotDto> pivotDtoList =
                            TestUtils.readObjectFromFile("json_objects/pivots_animation_to_translate.json", new TypeReference<>() {});
                    request.setTargetPivots(pivotDtoList);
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
        assertThat(response).hasSize(2);
        PivotDto targetPivotDto = response.getFirst();
        Assertions.assertEquals("9054511_idFoyerSF", targetPivotDto.getIdFoyerSF());
    }
}
