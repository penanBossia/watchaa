package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.systemtranslation;

import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.SystemTranslationContext;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
@Order(20)
@RequiredArgsConstructor
public class UpdateTargetPivotsStep implements Handler<SystemTranslationContext> {

    @Override public boolean process(SystemTranslationContext request) {

        Map<String, String> labelsMap = request.getLabelsMap();
        List<PivotDto> targetPivots = request.getTargetPivots();
        // parcours des targetPivots pour mise à jour des variables (foyer, individus et equipement)
        String targetSystem = request.getTargetSystem().name();
        for (PivotDto targetPivot : targetPivots) {
            // MAJ des variables foyer
            updateVariablesLabel(targetPivot.getVariables(), labelsMap, targetSystem, Constants.ENTITY_FOYER);
            // MAJ des variables individus
            targetPivot.getIndividus().forEach(individu ->
                    updateVariablesLabel(individu.getVariables(), labelsMap, targetSystem, Constants.ENTITY_INDIVIDU));
            // MAJ des variables equipement
            targetPivot.getEquipements().forEach(equipement ->
                    updateVariablesLabel(equipement.getVariables(), labelsMap, targetSystem, Constants.ENTITY_EQUIPEMENT));
        }

        return false;
    }

    private void updateVariablesLabel(List<PivotDto.Variable> variables, Map<String, String> labelsMap,
                                      String targetSystem, String entityType) {
        variables.forEach(variable -> {
            variable.setField(labelsMap.get(variable.getField()));
            variable.setTable(entityType);
            variable.setDestination(targetSystem);
        });
    }

}
