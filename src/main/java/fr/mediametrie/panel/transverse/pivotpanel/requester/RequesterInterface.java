package fr.mediametrie.panel.transverse.pivotpanel.requester;

import fr.mediametrie.panel.transverse.pivotpanel.requester.external.dto.RDMVariable;

import java.util.List;

public interface RequesterInterface {
    List<RDMVariable> getDataDictionaryBySource(String source);
}
