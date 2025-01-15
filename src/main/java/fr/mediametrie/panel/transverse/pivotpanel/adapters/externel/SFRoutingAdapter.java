package fr.mediametrie.panel.transverse.pivotpanel.adapters.externel;

import fr.mediametrie.panel.transverse.pivotpanel.domain.router.RouterOutputPort;
import fr.mediametrie.panel.transverse.pivotpanel.domain.translator.PivotObject;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class SFRoutingAdapter implements RouterOutputPort {
    @Override
    public void send(PivotObject pivotObject) {
        log.info("sending pivot object to Salesforce : {}", pivotObject.toString());
    }
}
