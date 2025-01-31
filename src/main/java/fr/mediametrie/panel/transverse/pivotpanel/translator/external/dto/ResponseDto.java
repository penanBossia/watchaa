package fr.mediametrie.panel.transverse.pivotpanel.translator.external.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Builder
@Data
public class ResponseDto {

    Map<String, List<PivotDto>> result;
    private List<String> warnings;

}
