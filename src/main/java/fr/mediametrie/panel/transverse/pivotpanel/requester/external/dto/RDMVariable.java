package fr.mediametrie.panel.transverse.pivotpanel.requester.external.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class RDMVariable {

    private int id;
    private String libelleCourt;
    private String libelleLong;
    private String debut;
    private String fin;
    private String typeEntite;
    private Source source;
    private String destination;
}
