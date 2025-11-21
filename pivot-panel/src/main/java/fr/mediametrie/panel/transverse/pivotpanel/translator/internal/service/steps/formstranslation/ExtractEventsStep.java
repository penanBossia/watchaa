package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.formstranslation;

import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotGFREvent;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotANIMATIONEvent;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.TypeSystem;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@Order(60)
@Component
public class ExtractEventsStep implements Handler<TranslationContext> {

    @Override
    public boolean process(TranslationContext request) {

        List<PivotDto> pivotsForGFR = getAllPivotForDestination(request.getPivotDtoList(), TypeSystem.GFR.name());
        List<PivotDto> pivotsForSF = getAllPivotForDestination(request.getPivotDtoList(), TypeSystem.ANIMATION.name());

        request.setPivotGFREvent(new PivotGFREvent(request.getSource(), pivotsForGFR));
        request.setPivotANIMATIONEvent(new PivotANIMATIONEvent(request.getSource(), pivotsForSF));

        return false;
    }

    private List<PivotDto> getAllPivotForDestination(final List<PivotDto> sources, final String destination) {
        if (sources == null || sources.isEmpty()) {
            return new ArrayList<>();
        }
        return sources.stream()
                .map(source -> filterByDestination(source, destination))
                .filter(isNonEmptyPivotPredicate()) // Garder uniquement les pivots avec une liste d'objectPivot non vide
                .toList();
    }

    /**
     *
     * @param pivot le pivot à filtrer
     * @param destination la destiantion de filtrage (GFR ou ANIMATION)
     * @return le pivot ne contenant que les variables dont la destiantion est spécifiée
     */
    public PivotDto filterByDestination(PivotDto pivot, String destination) {
        PivotDto filteredPivotDto = new PivotDto();
        filteredPivotDto.setIdFoyer(pivot.getIdFoyer());

        List<PivotDto.PivotObject> filteredObjects = new ArrayList<>();

        for (PivotDto.PivotObject pivotObject : pivot.getObjects()) {
            List<PivotDto.Variable> filteredVars = pivotObject.getVariables().stream()
                    .filter(v -> destination.equals(v.getDestination()))
                    .toList();

            if (!filteredVars.isEmpty()) {
                PivotDto.PivotObject filteredObject =
                        new PivotDto.PivotObject(pivotObject.getId(), pivotObject.getTable(), new ArrayList<>(filteredVars));
                filteredObjects.add(filteredObject);
            }
        }
        filteredPivotDto.setObjects(filteredObjects);
        return filteredPivotDto;
    }

    /**
     *
     * @return a predicate which retains only non-empty pivotDto
     * A pivot is non-empty if it is not null and has non-empty objects
     */
    private static Predicate<PivotDto> isNonEmptyPivotPredicate() {
        return pivotDto -> pivotDto != null && !pivotDto.getObjects().isEmpty();
    }
}
