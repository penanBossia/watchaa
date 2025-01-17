package fr.mediametrie.panel.transverse.pivotpanel.translator.externel.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PivotDto {
    private int id;
    private String libelleCourt;
    private String libelleLong;
    private String debut;
    private String fin;
    private String libelleVoxco;
    private String typeEntite;
    private String destination;
}
