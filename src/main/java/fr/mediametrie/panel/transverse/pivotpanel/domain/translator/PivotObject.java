package fr.mediametrie.panel.transverse.pivotpanel.domain.translator;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class PivotObject {
    private int id;
    private String libelleCourt;
    private String libelleLong;
    private String debut;
    private String fin;
    private String libelleVoxco;
    private String typeEntite;
    private List<Source> sources;
    private String destination;
    private List<Modalite> modalites;

    public boolean isForGpan() {
        return false;
    }

    public boolean isForSf() {
        return false;
    }
}
