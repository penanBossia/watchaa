package fr.mediametrie.panel.transverse.pivotpanel.router;

import fr.mediametrie.panel.transverse.pivotpanel.translator.external.dto.PivotDto;

import java.util.List;

public interface RouterInterface {
    void route(List<PivotDto> pivotDtos);
}
