package fr.mediametrie.panel.transverse.pivotpanel.common.dto;

import org.jmolecules.event.types.DomainEvent;

import java.util.List;

public record PivotGFREvent(String source, List<PivotDto> pivotDtoList) implements DomainEvent {}
