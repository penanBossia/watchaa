package fr.mediametrie.panel.transverse.pivotpanel.common.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class ResponseDto {

    private List<ControlDto> controlDtoList;
    private List<PivotDto> pivotDtoList;
    private PivotGPANEvent pivotGPANEvent;
    private PivotSFEvent pivotSFEvent;
}
