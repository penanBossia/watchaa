package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import fr.mediametrie.panel.transverse.pivotpanel.translator.external.event.PivotGpanEvent;
import fr.mediametrie.panel.transverse.pivotpanel.translator.external.event.PivotSFEvent;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.handler.TranslationHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

import static fr.mediametrie.panel.transverse.pivotpanel.translator.internal.configuration.ModuleConstants.GPAN;
import static fr.mediametrie.panel.transverse.pivotpanel.translator.internal.configuration.ModuleConstants.SALESFORCE;

@Component
@RequiredArgsConstructor
public class PublishEventsStep extends TranslationHandler<TranslationContext> {
    private final ApplicationEventPublisher eventPublisher;

    @Override
    public boolean process(TranslationContext context) {
        eventPublisher.publishEvent(new PivotGpanEvent(context.getResult().get(GPAN)));
        eventPublisher.publishEvent(new PivotSFEvent(context.getResult().get(SALESFORCE)));
        return handleNext(context);
    }
}