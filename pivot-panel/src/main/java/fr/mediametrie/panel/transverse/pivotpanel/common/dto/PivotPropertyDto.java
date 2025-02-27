package fr.mediametrie.panel.transverse.pivotpanel.common.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PivotPropertyDto {
    private String value;
    private String destination;
    private String type;
}
