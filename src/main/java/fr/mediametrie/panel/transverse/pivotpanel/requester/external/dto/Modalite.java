package fr.mediametrie.panel.transverse.pivotpanel.requester.external.dto;

import lombok.Data;

@Data
public class Modalite {

    private int id;
    private String libelle;
    private int numeroModaliteSource;
    private int numeroModaliteDestination;
}
