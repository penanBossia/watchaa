package fr.mediametrie.panel.transverse.pivotpanel.domain.translator;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class Source {
    private String libelleSource;
    private String obligatoire;
}
