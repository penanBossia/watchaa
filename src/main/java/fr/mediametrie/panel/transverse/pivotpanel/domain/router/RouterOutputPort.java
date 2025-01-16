package fr.mediametrie.panel.transverse.pivotpanel.domain.router;

import fr.mediametrie.panel.transverse.pivotpanel.domain.model.PivotObject;

public interface RouterOutputPort {

    void send(PivotObject pivotObject);
}
