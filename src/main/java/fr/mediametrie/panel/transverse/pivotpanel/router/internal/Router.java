package fr.mediametrie.panel.transverse.pivotpanel.router.internal;

import fr.mediametrie.panel.transverse.pivotpanel.router.RouterInterface;
import fr.mediametrie.panel.transverse.pivotpanel.translator.externel.event.PivotProcessedEvent;
import fr.mediametrie.panel.transverse.pivotpanel.translator.externel.dto.PivotDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class Router implements RouterInterface {

    @EventListener
    void onPivotProcessedEvent(PivotProcessedEvent event) {
        this.route(event.pivot());

    }

    @Override
    public void route(PivotDto pivot) {
        log.info("Pivot processed event: {}", pivot);
    }
}
