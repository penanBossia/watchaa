package fr.mediametrie.panel.transverse.pivotpanel.translator.external.event;

import fr.mediametrie.panel.transverse.pivotpanel.translator.external.dto.PivotDto;
import org.jmolecules.event.types.DomainEvent;

import java.util.List;

public record PivotGpanEvent(List<PivotDto> pivotDtos) implements DomainEvent {}
