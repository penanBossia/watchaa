package fr.mediametrie.panel.transverse.pivotpanel.translator.external.dto;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.Controle;
import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Builder
@Data
public class ResponseDto {

    Map<String, List<PivotDto>> result;
    private List<Controle> controles;

}
