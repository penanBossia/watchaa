package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.systemtranslation;

import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotGFREvent;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotANIMATIONEvent;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.SystemTranslationContext;
import lombok.RequiredArgsConstructor;
import org.jmolecules.event.types.DomainEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
@Order(20)
@RequiredArgsConstructor
public class PublishTargetPivotsStep implements Handler<SystemTranslationContext> {

    private final ApplicationEventPublisher eventPublisher;

    @Override public boolean process(SystemTranslationContext request) {

        DomainEvent event = extractEvent(request);
        if (Objects.nonNull(event)) {
            eventPublisher.publishEvent(event);
        }

        return true;
    }


    private DomainEvent extractEvent(SystemTranslationContext request) {
        return switch (request.getTargetSystem()) {
            case GFR -> new PivotGFREvent(request.getSourceSystem().name(), request.getTargetPivots());
            case ANIMATION -> new PivotANIMATIONEvent(request.getSourceSystem().name(), request.getTargetPivots());
            default -> null;
        };
    }
}
