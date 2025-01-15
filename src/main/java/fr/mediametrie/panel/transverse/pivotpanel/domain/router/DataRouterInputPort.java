package fr.mediametrie.panel.transverse.pivotpanel.domain.router;

import fr.mediametrie.panel.transverse.pivotpanel.domain.translator.PivotObject;

public interface DataRouterInputPort {

    void routeData(PivotObject pivotObject);
}
