package fr.mediametrie.panel.transverse.pivotpanel.requester.internal;

import fr.mediametrie.mediamat.rdm.variablequestionnaire.VariableQuestionnaireDTO;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.port.RequesterInterface;
import fr.mediametrie.panel.transverse.pivotpanel.requester.external.RDMCallerInterface;
import fr.mediametrie.panel.transverse.pivotpanel.requester.internal.mapper.RDMVariableMapper;
import fr.mediametrie.panel.transverse.pivotpanel.requester.internal.model.VariableAnimation;
import fr.mediametrie.panel.transverse.pivotpanel.requester.internal.model.VariableGpan;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class RequesterService implements RequesterInterface {

    private final RDMCallerInterface rdmCaller;
    private final RDMVariableMapper rdmVariableMapper;

    @Override
    public List<RDMVariableDto> getDataDictionaryBySource(String source, String vague) {

        // 1. Appel au service variables questionnaires de RDM
        List<VariableQuestionnaireDTO> variableQuestionnaireDTOS = rdmCaller.callVariableQuestionnaireApi(source, vague);

        List<Integer> ids = variableQuestionnaireDTOS.stream().map(VariableQuestionnaireDTO::getId).toList();
        // 2. Appel au service variables gpan de RDM
        List<VariableGpan> variableGPans = rdmCaller.callVariableGpanApi(ids);
        // 3. Appel au service variables animation de RDM
        List<VariableAnimation> variableAnimations = rdmCaller.callVariableAnimationApi(ids);

        // 4. Transformation des données en liste RDMVariableDto
        List<RDMVariableDto> rdmVariableDtos = new ArrayList<>();
        variableGPans.stream().map(rdmVariableMapper::toDto).forEach(rdmVariableDtos::add);
        variableAnimations.stream().map(rdmVariableMapper::toDto).forEach(rdmVariableDtos::add);

        log.info("Récupération des variables questionnaire de RDM : {}", rdmVariableDtos);
        return rdmVariableDtos;
    }
}
