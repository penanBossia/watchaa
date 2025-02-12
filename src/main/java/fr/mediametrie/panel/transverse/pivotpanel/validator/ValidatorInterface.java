package fr.mediametrie.panel.transverse.pivotpanel.validator;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.CSVFile;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.Controle;

import java.util.List;
import java.util.Set;

public interface ValidatorInterface {

    List<Controle> validate(CSVFile file, Set<String> rdmVariables);
}
