package fr.mediametrie.panel.transverse.pivotpanel.domain.model;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class Source {
    private String libelleSource;
    private String obligatoire;
}
