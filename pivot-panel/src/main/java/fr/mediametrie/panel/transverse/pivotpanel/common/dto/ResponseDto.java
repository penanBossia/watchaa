package fr.mediametrie.panel.transverse.pivotpanel.common.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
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
    @JsonIgnore
    private List<PivotDto> pivotDtoList;
    private PivotGFREvent pivotGFREvent;
    private PivotANIMATIONEvent pivotANIMATIONEvent;
}
