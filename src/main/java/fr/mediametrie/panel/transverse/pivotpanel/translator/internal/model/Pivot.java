package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pivot {
    private int id;
    private String libelleCourt;
    private String libelleLong;
    private String debut;
    private String fin;
    private String libelleVoxco;
    private String typeEntite;
    private String destination;
}
