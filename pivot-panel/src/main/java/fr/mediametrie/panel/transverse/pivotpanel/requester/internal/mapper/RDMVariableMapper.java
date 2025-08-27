package fr.mediametrie.panel.transverse.pivotpanel.requester.internal.mapper;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.OperationalLinksDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RDMVariableMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "idVariable", ignore = true)
    @Mapping(target = "operationalLinks", ignore = true)
    @Mapping(target = "targetVariableId", source = "link.targetvariableId")
    @Mapping(target = "targetSystem", source = "link.targetSystem")
    @Mapping(target = "targetLabel", source = "link.targetVariableLabel")
//    @Mapping(target = "targetEntityType", source = "link.targetEntityType") // En attente de la MAJ côté RDM
    RDMVariableDto mapQuestionnaireToGFROrANIMATION(RDMVariableDto variableDto, OperationalLinksDto link);
}
