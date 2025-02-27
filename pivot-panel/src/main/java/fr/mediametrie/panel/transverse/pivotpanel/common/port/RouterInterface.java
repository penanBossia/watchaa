package fr.mediametrie.panel.transverse.pivotpanel.common.port;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;

import java.util.List;

public interface RouterInterface {

    void route(List<PivotDto> pivotDtoList);
}
