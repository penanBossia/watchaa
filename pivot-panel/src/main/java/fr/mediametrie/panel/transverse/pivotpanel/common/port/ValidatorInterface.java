package fr.mediametrie.panel.transverse.pivotpanel.common.port;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.CSVFileDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ControlDto;

import java.util.List;
import java.util.Set;

public interface ValidatorInterface {

    List<ControlDto> validate(String source, CSVFileDto file, Set<String> rdmVariables);
}
