package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotGPANEvent;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotSFEvent;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class PublishEventsStepTest {

    @Mock
    private ApplicationEventPublisher eventPublisher;

    @InjectMocks
    private PublishEventsStep publishEventsStep;

    @Test
    void itShouldPublishEvents() {
        TranslationContext context = new TranslationContext();
        context.setPivotGPANEvent(new PivotGPANEvent(new ArrayList<>()));
        context.setPivotSFEvent(new PivotSFEvent(new ArrayList<>()));

        boolean result = publishEventsStep.process(context);

        assertFalse(result);
        verify(eventPublisher, Mockito.times(2)).publishEvent(0);
    }
}
