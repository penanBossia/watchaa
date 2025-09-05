package fr.mediametrie.panel.transverse.pivotpanel.common.port;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;

import java.util.List;

public interface RequesterInterface {

    List<RDMVariableDto> getDataDictionaryBySource(String source, String vague);
    List<RDMVariableDto> getFilteredDataDictionaryForSystems(String sourceSystem, String targetSystem);
}
