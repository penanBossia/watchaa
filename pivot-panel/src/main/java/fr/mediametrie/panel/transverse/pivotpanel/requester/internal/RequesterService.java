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
        log.debug("Liste des variables questionnaire de RDM : {}", variableQuestionnaireDtos);

        List<RDMVariableDto> allUpdatedRDMVariables = new ArrayList<>(); // Liste des variables GFR et ANIMATION mise à jour
        List<RDMVariableDto> GFRVariableDtos = new ArrayList<>(); // Liste des variables GFR MAJ
        List<RDMVariableDto> ANIMATIONVariableDtos = new ArrayList<>(); // liste des variables ANIMATION MAJ

        // extraction des variables GFR et ANIMATION à partir des variables QUESTIONNAIRE
        extractGFRAndAnimationVariables(variableQuestionnaireDtos, GFRVariableDtos, ANIMATIONVariableDtos);

        // MAJ des targetEntityType des variables ANIMATION
        // Cette MAJ ne sera plus nécessaire lorsque RDM aura rajouté dans l'objet link le typeEntiteCible
        if ( !ANIMATIONVariableDtos.isEmpty()) {
            updateVariablesWithTargetEntityType(ANIMATIONVariableDtos);
            allUpdatedRDMVariables.addAll(ANIMATIONVariableDtos);
        }
        allUpdatedRDMVariables.addAll(GFRVariableDtos);
        log.debug("Liste des variables mise à jour : {}", allUpdatedRDMVariables);
        return allUpdatedRDMVariables;
    }

    @Override
    public List<RDMVariableDto> getFilteredDataDictionaryForSystems(String sourceSystem, String targetSystem) {
        List<RDMVariableDto> sourceVariables = rdmCaller.callVariableForSystem(sourceSystem);
        log.debug("Liste des variables du system {} : {}", sourceSystem, sourceVariables);
        // Extraction des variables source qui ont des liens avec le targetSystem
        List<RDMVariableDto> updatedVariables = getVariablesUpdatedWithTargetSystemLink(sourceVariables, targetSystem);
        if (!updatedVariables.isEmpty()) {
            updateVariablesWithTargetEntityType(updatedVariables);
        }
        return updatedVariables;
    }


    private void extractGFRAndAnimationVariables(List<RDMVariableDto> variableQuestionnaireDtos,
                                                                 List<RDMVariableDto> GFRVariableDtos,
                                                                 List<RDMVariableDto> ANIMATIONVariableDtos) {
        // parcours les variables questionnaire
        for (RDMVariableDto variableQuestionnaireDto : variableQuestionnaireDtos) {
            // Toute varibale questionnaire sera MAJ en priorité avec son lien ANIMATION
            Optional<OperationalLinksDto> oANIMATIONLink = getOperationalLink(variableQuestionnaireDto, Constants.TYPE_SYSTEM_ANIMATION);
            if (oANIMATIONLink.isPresent()) {
                OperationalLinksDto link = oANIMATIONLink.get();
                RDMVariableDto ANIMATIONVariableDto =
                        rdmVariableMapper.mapToLinkedVariable(variableQuestionnaireDto, link);
                ANIMATIONVariableDtos.add(ANIMATIONVariableDto);
            } else {
                Optional<OperationalLinksDto> oGFRLink = getOperationalLink(variableQuestionnaireDto, Constants.TYPE_SYSTEM_GFR);
                oGFRLink.ifPresent(link -> {
                    RDMVariableDto GFRVariableDto =
                            rdmVariableMapper.mapToLinkedVariable(variableQuestionnaireDto, link);
                    GFRVariableDtos.add(GFRVariableDto);
                });
            }
        }
    }

    private List<RDMVariableDto> getVariablesUpdatedWithTargetSystemLink(List<RDMVariableDto> variablesToUpdate,
                                                                         String targetSystem) {
        List<RDMVariableDto> updatedVariableWithLinkList = new ArrayList<>();
        for (RDMVariableDto sourceVariable : variablesToUpdate) {
            Optional<OperationalLinksDto> oTargetLink = getOperationalLink(sourceVariable, targetSystem);
            oTargetLink.ifPresent(link -> {
                RDMVariableDto updatedVariableWithLink = rdmVariableMapper.mapToLinkedVariable(sourceVariable, link);
                updatedVariableWithLinkList.add(updatedVariableWithLink);
            });
        }
        return updatedVariableWithLinkList;
    }

    private Optional<OperationalLinksDto> getOperationalLink(RDMVariableDto variableDto, String targetSystem) {
        return variableDto.getOperationalLinks().stream()
                .filter(link -> targetSystem.equalsIgnoreCase(link.getTargetSystem()))
                .findFirst();
    }

    private void updateVariablesWithTargetEntityType(List<RDMVariableDto> variablesToUpdate) {
        List<Integer> ids = variablesToUpdate.stream().map(RDMVariableDto::getTargetVariableId).toList();
        Map<Integer, RDMVariableDto> variablesWithEntityTypeMap =
                rdmCaller.callVariableQuestionnaireApi(ids).stream()
                        .collect(Collectors.toMap(RDMVariableDto::getId, Function.identity(), (existing, replacement) -> existing));

        variablesToUpdate.forEach(variableDto -> {
            RDMVariableDto variableDtoWithUpdatedTarget = variablesWithEntityTypeMap.get(variableDto.getTargetVariableId());
            if (Objects.nonNull(variableDtoWithUpdatedTarget)) {
                variableDto.setTargetEntityType(variableDtoWithUpdatedTarget.getSourceEntityType());
            }
        });
    }
}
