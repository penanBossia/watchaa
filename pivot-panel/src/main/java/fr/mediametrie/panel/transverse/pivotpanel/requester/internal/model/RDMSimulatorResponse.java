package fr.mediametrie.panel.transverse.pivotpanel.requester.internal.model;

import fr.mediametrie.mediamat.rdm.variablequestionnaire.VariableQuestionnaireDTO;
import lombok.Data;

@Data
public class RDMSimulatorResponse {

    private PaginatedResponse<VariableQuestionnaireDTO> variablesQuestionnaire;
    private PaginatedResponse<VariableGpan> variablesGpan;
    private PaginatedResponse<VariableAnimation> variablesAnimation;
}
