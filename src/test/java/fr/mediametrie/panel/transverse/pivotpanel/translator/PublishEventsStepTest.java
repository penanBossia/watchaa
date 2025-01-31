package fr.mediametrie.panel.transverse.pivotpanel.translator;

import fr.mediametrie.panel.transverse.pivotpanel.translator.external.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.external.event.PivotGpanEvent;
import fr.mediametrie.panel.transverse.pivotpanel.translator.external.event.PivotSFEvent;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.PublishEventsStep;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class PublishEventsStepTest {

    @Mock
    private ApplicationEventPublisher eventPublisher;

    @InjectMocks
    private PublishEventsStep publishEventsStep;

    @Test
    void testProcess_PublishEvents() {
        TranslationContext context = new TranslationContext();
        context.setResult(Map.of(
                "GPAN", List.of(new PivotDto("1", Collections.emptyList())),
                "SALESFORCE", List.of(new PivotDto("1", Collections.emptyList()))
        ));

        boolean result = publishEventsStep.process(context);

        assertTrue(result);
        verify(eventPublisher).publishEvent(any(PivotGpanEvent.class));
        verify(eventPublisher).publishEvent(any(PivotSFEvent.class));
    }

    @Test
    void testProcess_PublishEventsWithEmptyResult() {
        TranslationContext context = new TranslationContext();
        context.setResult(Collections.emptyMap());

        boolean result = publishEventsStep.process(context);

        assertTrue(result);
    }
}
