package fr.mediametrie.panel.transverse.pivotpanel.router.internal;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotANIMATIONEvent;
import fr.mediametrie.panel.transverse.pivotpanel.common.port.RouterInterface;
import lombok.extern.slf4j.Slf4j;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class ANIMATIONRouter implements RouterInterface {

    @ApplicationModuleListener
    void onPivotProcessedEvent(PivotANIMATIONEvent event) {
        this.route(event.pivotDtoList());
    }

    @Override
    public void route(List<PivotDto> pivotDtoList) {
        log.debug("Pivots envoyés vers SALESFORCE : {}", pivotDtoList);
    }
}
