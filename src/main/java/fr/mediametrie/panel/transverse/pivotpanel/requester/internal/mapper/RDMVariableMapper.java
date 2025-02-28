package fr.mediametrie.panel.transverse.pivotpanel.requester.internal.mapper;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.requester.internal.model.VariableAnimation;
import fr.mediametrie.panel.transverse.pivotpanel.requester.internal.model.VariableGpan;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RDMVariableMapper {

    @Mapping(target = "label", source = "libelle")
    @Mapping(target = "description", source = "description")
    @Mapping(target = "start", source = "debut")
    @Mapping(target = "end", source = "fin")
    RDMVariableDto toDto(VariableGpan variableGpan);

    @Mapping(target = "label", source = "libelle")
    @Mapping(target = "description", source = "description")
    @Mapping(target = "start", source = "debut")
    @Mapping(target = "end", source = "fin")
    RDMVariableDto toDto(VariableAnimation variableAnimation);
}
