package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.mapper;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.Objects;

@Mapper(componentModel = "spring")
public interface PivotDtoMapper {

    default List<PivotDto.Variable> mapVariables(List<PivotDto.Variable> variables) {
        if (Objects.nonNull(variables)) {
            return variables.stream().map(this::cloneVariableDto).toList();
        }
        return null;
    }

    default List<PivotDto.PivotIndividuDto> mapIndividus(List<PivotDto.PivotIndividuDto> individuDtos) {
        if (Objects.nonNull(individuDtos)) {
            return individuDtos.stream().map(this::cloneIndividuDto).toList();
        }
        return null;
    }

    default List<PivotDto.PivotEquipementDto> mapEquipements(List<PivotDto.PivotEquipementDto> equipementDtos) {
        if (Objects.nonNull(equipementDtos)) {
            return equipementDtos.stream().map(this::cloneEquipementDto).toList();
        }
        return null;
    }

    @Mapping(target = "variables", expression = "java(mapVariables(pivotDto.getVariables()))")
    @Mapping(target = "individus", expression = "java(mapIndividus(pivotDto.getIndividus()))")
    @Mapping(target = "equipements", expression = "java(mapEquipements(pivotDto.getEquipements()))")
    PivotDto clonePivotDto(PivotDto pivotDto);

    @Mapping(target = "variables", expression = "java(mapVariables(pivotIndividuDto.getVariables()))")
    PivotDto.PivotIndividuDto cloneIndividuDto(PivotDto.PivotIndividuDto pivotIndividuDto);

    @Mapping(target = "variables", expression = "java(mapVariables(pivotEquipementDto.getVariables()))")
    PivotDto.PivotEquipementDto cloneEquipementDto(PivotDto.PivotEquipementDto pivotEquipementDto);

    PivotDto.Variable cloneVariableDto(PivotDto.Variable pivotVariableDto);
}
