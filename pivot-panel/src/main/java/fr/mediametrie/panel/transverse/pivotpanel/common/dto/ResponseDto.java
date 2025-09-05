package fr.mediametrie.panel.transverse.pivotpanel.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResponseDto {

    private List<ControlDto> controlDtoList;
    private List<PivotDto> pivotDtoList;
    private PivotGPANEvent pivotGPANEvent;
    private PivotSFEvent pivotSFEvent;
}
