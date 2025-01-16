package fr.mediametrie.panel.transverse.pivotpanel.domain.router;

import fr.mediametrie.panel.transverse.pivotpanel.domain.model.PivotObject;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class DataRouter implements DataRouterUseCase {

    private final RouterOutputPort gpanRouter;
    private final RouterOutputPort sfRouter;

    public void routeData(PivotObject pivotObject) {

        if (pivotObject.isForGpan()) {
            gpanRouter.send(pivotObject);
        } else if (pivotObject.isForSf()) {
            sfRouter.send(pivotObject);
        } else {
            throw new IllegalArgumentException("Unknown destination for the data");
        }
    }
}
