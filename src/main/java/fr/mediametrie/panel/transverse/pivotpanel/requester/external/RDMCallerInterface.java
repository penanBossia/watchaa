package fr.mediametrie.panel.transverse.pivotpanel.requester.external;

import fr.mediametrie.mediamat.rdm.variablequestionnaire.VariableQuestionnaireDTO;
import fr.mediametrie.panel.transverse.pivotpanel.requester.internal.model.VariableAnimation;
import fr.mediametrie.panel.transverse.pivotpanel.requester.internal.model.VariableGpan;

import java.util.List;

public interface RDMCallerInterface {

    List<VariableQuestionnaireDTO> callVariableQuestionnaireApi(String source, String vague);
    List<VariableGpan> callVariableGpanApi(List<Integer> ids);
    List<VariableAnimation> callVariableAnimationApi(List<Integer> ids);
}
