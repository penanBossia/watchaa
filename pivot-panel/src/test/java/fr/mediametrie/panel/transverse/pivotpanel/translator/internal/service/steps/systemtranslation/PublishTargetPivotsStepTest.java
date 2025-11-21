package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.systemtranslation;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.*;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.SystemTranslationContext;
import org.jmolecules.event.types.DomainEvent;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import org.springframework.context.ApplicationEventPublisher;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PublishTargetPivotsStepTest {

    private final ApplicationEventPublisher publisher = Mockito.mock(ApplicationEventPublisher.class);
    ArgumentCaptor<PivotGFREvent> GFREventCaptor = ArgumentCaptor.forClass(PivotGFREvent.class);
    ArgumentCaptor<PivotANIMATIONEvent> ANIMATIONEventCaptor = ArgumentCaptor.forClass(PivotANIMATIONEvent.class);

    final PublishTargetPivotsStep step = new PublishTargetPivotsStep(publisher);

    public static Stream<Arguments> createTestParams() {
        return Stream.of(
                Arguments.of(TypeSystem.GFR),
                Arguments.of(TypeSystem.ANIMATION),
                Arguments.of(TypeSystem.QUESTIONNAIRE)
        );
    }

    @ParameterizedTest
    @MethodSource("createTestParams")
    void itShouldPublishEvent(TypeSystem targetSystem) {
        // given
        SystemTranslationContext request = new SystemTranslationContext();
        request.setTargetPivots(List.of(new PivotDto()));
        request.setTargetSystem(targetSystem);
        request.setSourceSystem(TypeSystem.ANIMATION);

        // when
        boolean halt = step.process(request);

        // then
        assertTrue(halt);
        if (targetSystem == TypeSystem.GFR) {
            Mockito.verify(publisher).publishEvent(GFREventCaptor.capture());
            PivotGFREvent GFREvent = GFREventCaptor.getValue();
            assertEquals(TypeSystem.ANIMATION.name(), GFREvent.source());

        } else if (targetSystem == TypeSystem.ANIMATION) {
            Mockito.verify(publisher).publishEvent(ANIMATIONEventCaptor.capture());
            PivotANIMATIONEvent sfEvent = ANIMATIONEventCaptor.getValue();
            assertEquals(TypeSystem.ANIMATION.name(), sfEvent.source());

        } else {
            Mockito.verify(publisher, Mockito.never()).publishEvent(Mockito.any(DomainEvent.class));
        }
    }
}