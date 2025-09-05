package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.systemtranslation;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotGPANEvent;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotSFEvent;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.TypeSystem;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.SystemTranslationContext;
import org.jmolecules.event.types.DomainEvent;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mockito;
import org.springframework.context.ApplicationEventPublisher;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

class PublishTargetPivotsStepTest {

    private final ApplicationEventPublisher publisher = Mockito.mock(ApplicationEventPublisher.class);

    final PublishTargetPivotsStep step = new PublishTargetPivotsStep(publisher);

    public static Stream<Arguments> createTestParams() {
        return Stream.of(Arguments.of(TypeSystem.GFR), Arguments.of(TypeSystem.ANIMATION), Arguments.of(TypeSystem.QUESTIONNAIRE));
    }

    @ParameterizedTest
    @MethodSource("createTestParams")
    void itShouldPublishEvent(TypeSystem typeSystem) {
        // given
        SystemTranslationContext request = new SystemTranslationContext();
        request.setTargetPivots(List.of(new PivotDto()));
        request.setTargetSystem(typeSystem);

        // when
        boolean halt = step.process(request);

        // then
        assertTrue(halt);
        if (typeSystem == TypeSystem.GFR) {
            Mockito.verify(publisher, Mockito.times(1)).publishEvent(Mockito.any(PivotGPANEvent.class));
        } else if (typeSystem == TypeSystem.ANIMATION) {
            Mockito.verify(publisher, Mockito.times(1)).publishEvent(Mockito.any(PivotSFEvent.class));
        } else {
            Mockito.verify(publisher, Mockito.never()).publishEvent(Mockito.any(DomainEvent.class));
        }
    }
}