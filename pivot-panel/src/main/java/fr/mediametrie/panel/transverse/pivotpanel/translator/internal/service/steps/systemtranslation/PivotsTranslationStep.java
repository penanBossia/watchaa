package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.systemtranslation;

import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.SystemTranslationContext;
import lombok.RequiredArgsConstructor;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
@Order(10)
@RequiredArgsConstructor
public class PivotsTranslationStep implements Handler<SystemTranslationContext> {

    @Override
    public boolean process(SystemTranslationContext request) {

        if (CollectionUtils.isEmpty(request.getSourcePivots())) {
            return true;
        }
        List<PivotDto> newPivots = request.getSourcePivots().stream()
                .filter(pivotDto -> Objects.nonNull(pivotDto.getIdFoyer()))
                .filter(pivotDto -> Objects.nonNull(pivotDto.getIdFoyerSF()))
                .filter(pivotDto -> CollectionUtils.isNotEmpty(pivotDto.getObjects()))
                .map(pivotDto -> this.translatePivot(pivotDto, request))
                .toList();

        request.setTargetPivots(newPivots);
        return false;
    }

    /**
     *
     * @param sourcePivotDto le pivot à transformer
     * @param context le contexte de traduction contenant le dictionnaire RDM
     * @return le pivot transformé
     * 1. Parcourir les objets du pivot source
     * 2. Pour chaque objet, construire une map de variables par table cible (targetEntityType)
     * 3. Pour chaque table cible, construire un PivotObject
     * 4. Construire le PivotDto final
     */
    private PivotDto translatePivot(PivotDto sourcePivotDto, SystemTranslationContext context) {

        List<PivotDto.PivotObject> targetObjectList = new ArrayList<>();

        for (PivotDto.PivotObject sourceObject : sourcePivotDto.getObjects()) {
            // Regrouper les variables par table cible en conservant l'ordre d'apparition dans le pivot source
            Map<String, List<PivotDto.Variable>> targetVarsByTargetEntityMap = new LinkedHashMap<>();
            String sourceEntityType = sourceObject.getTable();
            for (PivotDto.Variable sourceVar : sourceObject.getVariables()) {
                RDMVariableDto rdmVariableDto = context.findBySourceLabelAndEntityType(sourceVar.getField(), sourceEntityType);
                if (rdmVariableDto != null) {
                    // On ajoute la variable transformée dans la table correspondante
                    targetVarsByTargetEntityMap
                            .computeIfAbsent(rdmVariableDto.getTargetEntityType(), t -> new ArrayList<>())
                            .add(new PivotDto.Variable(rdmVariableDto.getTargetLabel(), sourceVar.getValue()));
                }
            }
            // Créer un PivotObject par table cible
            for (Map.Entry<String, List<PivotDto.Variable>> entry : targetVarsByTargetEntityMap.entrySet()) {
                PivotDto.PivotObject targetObject =
                        new PivotDto.PivotObject(sourceObject.getId(), entry.getKey(), entry.getValue());
                targetObjectList.add(targetObject);
            }
        }

        // Construire le PivotDto final
        PivotDto result = new PivotDto();
        result.setIdFoyer(sourcePivotDto.getIdFoyer());
        result.setIdFoyerSF(sourcePivotDto.getIdFoyerSF());
        result.setObjects(targetObjectList);

        return result;
    }
}

