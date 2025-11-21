package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.formstranslation;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotGFREvent;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotANIMATIONEvent;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import org.springframework.context.ApplicationEventPublisher;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;

class PublishEventsStepTest {

    ApplicationEventPublisher publisher = Mockito.mock(ApplicationEventPublisher.class);
    ArgumentCaptor<PivotGFREvent> GFREventCaptor = ArgumentCaptor.forClass(PivotGFREvent.class);
    ArgumentCaptor<PivotANIMATIONEvent> sfEventCaptor = ArgumentCaptor.forClass(PivotANIMATIONEvent.class);

    PublishEventsStep step = new PublishEventsStep(publisher);

    @Test
    void itShouldPublishEvents() {
        // given
        TranslationContext context = new TranslationContext();
        context.setPivotGFREvent(new PivotGFREvent("CATI", new ArrayList<>()));
        context.setPivotANIMATIONEvent(new PivotANIMATIONEvent("CATI", new ArrayList<>()));

        // when
        boolean result = step.process(context);

        // then
        assertFalse(result);
        verify(publisher).publishEvent(GFREventCaptor.capture());
        verify(publisher).publishEvent(sfEventCaptor.capture());

        PivotGFREvent GFREvent = GFREventCaptor.getValue();
        PivotANIMATIONEvent ANIMATIONEvent = sfEventCaptor.getValue();
        assertEquals("CATI", GFREvent.source());
        assertEquals(0, GFREvent.pivotDtoList().size());
        assertEquals("CATI", ANIMATIONEvent.source());
        assertEquals(0, ANIMATIONEvent.pivotDtoList().size());
    }
}