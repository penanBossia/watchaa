package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Order(60)
@Component
@RequiredArgsConstructor
public class PublishEventsStep implements Handler<TranslationContext> {

    private final ApplicationEventPublisher eventPublisher;

    @Override
    public boolean process(TranslationContext context) {
        // todo : Trouver une solution pour la taille max des events en base de données
        // eventPublisher.publishEvent(context.getPivotGPANEvent());
        eventPublisher.publishEvent(context.getPivotGPANEvent().pivotDtoList().size());
        // eventPublisher.publishEvent(context.getPivotSFEvent());
        eventPublisher.publishEvent(context.getPivotSFEvent().pivotDtoList().size());
        return false;
    }
}