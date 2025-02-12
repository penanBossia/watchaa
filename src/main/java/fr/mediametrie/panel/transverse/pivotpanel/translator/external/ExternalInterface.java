package fr.mediametrie.panel.transverse.pivotpanel.translator.external;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.CSVFile;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.Controle;
import fr.mediametrie.panel.transverse.pivotpanel.requester.external.dto.RDMVariable;

import java.util.List;
import java.util.Set;

public interface ExternalInterface {

    List<RDMVariable> getDataDictionaryBySource(String source);

    List<Controle> validate(CSVFile file, Set<String> rdmVariables);
}
