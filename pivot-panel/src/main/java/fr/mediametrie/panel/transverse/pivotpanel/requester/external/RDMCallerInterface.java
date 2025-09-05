package fr.mediametrie.panel.transverse.pivotpanel.requester.external;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;

import java.util.List;

public interface RDMCallerInterface {

    List<RDMVariableDto> callVariableQuestionnaireApi(String source, String vague);
    List<RDMVariableDto> callVariableForSystem(String system);
    List<RDMVariableDto> callVariableQuestionnaireApi(List<Integer> idsList);
}
