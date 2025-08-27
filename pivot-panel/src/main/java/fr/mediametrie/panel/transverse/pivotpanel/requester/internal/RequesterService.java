package fr.mediametrie.panel.transverse.pivotpanel.requester.internal;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.OperationalLinksDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.port.RequesterInterface;
import fr.mediametrie.panel.transverse.pivotpanel.requester.external.RDMCallerInterface;
import fr.mediametrie.panel.transverse.pivotpanel.requester.internal.mapper.RDMVariableMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class RequesterService implements RequesterInterface {

    private final RDMCallerInterface rdmCaller;
    private final RDMVariableMapper rdmVariableMapper;

    @Override
    public List<RDMVariableDto> getDataDictionaryBySource(String source, String vague) {

        // 1. Recupération des variables questionnaire
        List<RDMVariableDto> variableQuestionnaireDtos = rdmCaller.callVariableQuestionnaireApi(source, vague);
        log.info("Liste des variables questionnaire de RDM : {}", variableQuestionnaireDtos);

        List<RDMVariableDto> allUpdatedRDMVariables = new ArrayList<>(); // Liste des variables GFR et ANIMATION mise à jour
        List<RDMVariableDto> GFRVariableDtos = new ArrayList<>(); // Liste des variables GFR MAJ
        List<RDMVariableDto> ANIMATIONVariableDtos = new ArrayList<>(); // liste des variables ANIMATION MAJ

        // extraction des variables GFR et ANIMATION à partir des variables QUESTIONNAIRE
        extractGFRAndAnimationVariables(variableQuestionnaireDtos, GFRVariableDtos, ANIMATIONVariableDtos);

        // MAJ des targetEntityType des variables ANIMATION
        // Cette MAJ ne sera plus nécessaire lorsque RDM aura rajouté dans l'objet link le typeEntiteCible
        List<RDMVariableDto> updateANIMATIONVariables = updateANIMATIONVariablesTargetEntityType(ANIMATIONVariableDtos);

        allUpdatedRDMVariables.addAll(GFRVariableDtos);
        allUpdatedRDMVariables.addAll(updateANIMATIONVariables);

        log.info("Liste des variables mise à jour : {}", allUpdatedRDMVariables);
        return allUpdatedRDMVariables;
    }


    private void extractGFRAndAnimationVariables(List<RDMVariableDto> variableQuestionnaireDtos,
                                                                 List<RDMVariableDto> GFRVariableDtos,
                                                                 List<RDMVariableDto> ANIMATIONVariableDtos) {
        // parcours les variables questionnaire
        for (RDMVariableDto variableQuestionnaireDto : variableQuestionnaireDtos) {
            Optional<OperationalLinksDto> oGFRLink = getOperationalLink(variableQuestionnaireDto, Constants.TYPE_SYSTEM_GFR);
            oGFRLink.ifPresent(link -> {
                RDMVariableDto GFRVariableDto =
                        rdmVariableMapper.mapQuestionnaireToGFROrANIMATION(variableQuestionnaireDto, link);
                GFRVariableDtos.add(GFRVariableDto);
            });
            Optional<OperationalLinksDto> oANIMATIONLink = getOperationalLink(variableQuestionnaireDto, Constants.TYPE_SYSTEM_ANIMATION);
            oANIMATIONLink.ifPresent(link -> {
                RDMVariableDto ANIMATIONVariableDto =
                        rdmVariableMapper.mapQuestionnaireToGFROrANIMATION(variableQuestionnaireDto, link);
                ANIMATIONVariableDtos.add(ANIMATIONVariableDto);
            });
        }
    }

    private Optional<OperationalLinksDto> getOperationalLink(RDMVariableDto variableDto, String targetSystem) {
        return variableDto.getOperationalLinks().stream()
                .filter(link -> targetSystem.equalsIgnoreCase(link.getTargetSystem()))
                .findFirst();
    }

    private List<RDMVariableDto> updateANIMATIONVariablesTargetEntityType(List<RDMVariableDto> ANIMATIONVariableDtos) {
        List<RDMVariableDto> updatedANIMATIONVariableDtos = new ArrayList<>();
        List<Integer> ids = ANIMATIONVariableDtos.stream().map(RDMVariableDto::getTargetVariableId).toList();
        Map<Integer, RDMVariableDto> variablesWithANIMATIONTargetMap =
                rdmCaller.callVariableQuestionnaireApi(ids).stream()
                        .collect(Collectors.toMap(RDMVariableDto::getIdVariable, Function.identity()));

        ANIMATIONVariableDtos.forEach(variableDto -> {
            RDMVariableDto variableDtoWithUpdatedTarget = variablesWithANIMATIONTargetMap.get(variableDto.getTargetVariableId());
            if (Objects.nonNull(variableDtoWithUpdatedTarget)) {
                variableDto.setTargetEntityType(variableDtoWithUpdatedTarget.getSourceEntityType());
                updatedANIMATIONVariableDtos.add(variableDto);
            }
        });
        return updatedANIMATIONVariableDtos;
    }
}
