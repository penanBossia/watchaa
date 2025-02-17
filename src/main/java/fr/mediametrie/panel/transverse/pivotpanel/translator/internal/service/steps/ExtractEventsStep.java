package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotGPANEvent;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotPropertyDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotSFEvent;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import static fr.mediametrie.panel.transverse.pivotpanel.common.ModuleConstants.GPAN;
import static fr.mediametrie.panel.transverse.pivotpanel.common.ModuleConstants.SALESFORCE;

@Order(50)
@Component
public class ExtractEventsStep implements Handler<TranslationContext> {

    @Override
    public boolean process(TranslationContext request) {

        final List<PivotDto> pivotListForGPAN = getAllPivotForDestination(request.getPivotDtoList(), GPAN);
        final List<PivotDto> pivotListForSF = getAllPivotForDestination(request.getPivotDtoList(), SALESFORCE);
        request.setPivotGPANEvent(new PivotGPANEvent(pivotListForGPAN));
        request.setPivotSFEvent(new PivotSFEvent(pivotListForSF));
        return false;
    }

    private List<PivotDto> getAllPivotForDestination(final List<PivotDto> sources, final String destination) {
        if (sources == null || sources.isEmpty()) {
            return new ArrayList<>();
        }
        return sources.stream()
                .map(source -> filterByDestination(source, destination)) // Filtrer chaque objet individuellement
                .filter(filteredObject -> filteredObject != null &&
                        (!filteredObject.getProperties().isEmpty() ||
                                (filteredObject.getChildren() != null && !filteredObject.getChildren().isEmpty()))) // Garder seulement les objets avec des propriétés ou des enfants filtrés
                .collect(Collectors.toList());
    }

    private static PivotDto filterByDestination(PivotDto source, String destination) {
        if (source == null) {
            return null;
        }

        PivotDto filteredObject = new PivotDto();
        filteredObject.setId(source.getId());

        if (source.getProperties() != null) {
            Map<String, PivotPropertyDto> filteredProperties = source.getProperties().entrySet().stream()
                    .filter(entry -> destination.equals(entry.getValue().getDestination()))
                    .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
            filteredObject.setProperties(filteredProperties);
        }

        if (source.getChildren() != null) {
            List<PivotDto> filteredChildren = source.getChildren().stream()
                    .map(child -> filterByDestination(child, destination))
                    .filter(isNonEmptyPivotPredicate())
                    .collect(Collectors.toList());
            filteredObject.setChildren(filteredChildren);
        }
        return filteredObject;
    }

    /**
     *
     * @return a predicate which retains only non-empty pivotDto
     * A pivot is non-empty if it is not null and one of the following conditions is met:
     * - it has non-empty properties map
     * - it has a non-empty list of children
     */
    private static Predicate<PivotDto> isNonEmptyPivotPredicate() {
        return pivotDto -> pivotDto != null &&
                (!pivotDto.getProperties().isEmpty() ||
                        (Objects.nonNull(pivotDto.getChildren()) && !pivotDto.getChildren().isEmpty()));
    }
}