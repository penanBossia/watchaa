package fr.mediametrie.panel.transverse.pivotpanel.router.internal;

import fr.mediametrie.panel.transverse.pivotpanel.router.RouterInterface;
import fr.mediametrie.panel.transverse.pivotpanel.translator.external.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.external.event.PivotGpanEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class GpanRouter implements RouterInterface {

    @ApplicationModuleListener
    void onPivotProcessedEvent(PivotGpanEvent event) {
        this.route(event.pivotDtos());
    }

    @Override
    public void route(List<PivotDto> pivotDtos) {
        log.info("Pivots envoyés vers GPAN : {}", pivotDtos);
    }
}
