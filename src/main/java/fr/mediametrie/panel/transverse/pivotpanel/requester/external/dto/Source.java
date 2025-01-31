package fr.mediametrie.panel.transverse.pivotpanel.requester.external.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class Source {

    private String libelleVoxco;
    private boolean obligatoire;
    private List<String> fichier;

    private List<Modalite> modalites;
}
