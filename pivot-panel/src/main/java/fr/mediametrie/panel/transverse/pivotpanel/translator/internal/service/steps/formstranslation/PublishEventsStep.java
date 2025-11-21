package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.formstranslation;

import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Order(70)
@Component
@RequiredArgsConstructor
public class PublishEventsStep implements Handler<TranslationContext> {

    private final ApplicationEventPublisher eventPublisher;

    @Override
    public boolean process(TranslationContext context) {
         eventPublisher.publishEvent(context.getPivotGFREvent());
         eventPublisher.publishEvent(context.getPivotANIMATIONEvent());
        return false;
    }
}