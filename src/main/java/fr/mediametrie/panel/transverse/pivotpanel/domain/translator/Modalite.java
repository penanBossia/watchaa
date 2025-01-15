package fr.mediametrie.panel.transverse.pivotpanel.domain.translator;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class Modalite {

    private int id;
    private String libelle;
    private int numeroModaliteSource;
    private int numeroModaliteDestination;
}
