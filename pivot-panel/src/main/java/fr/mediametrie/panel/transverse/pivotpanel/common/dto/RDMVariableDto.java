package fr.mediametrie.panel.transverse.pivotpanel.common.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Builder
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class RDMVariableDto {

    private String id;
    private int idVariable;
    @JsonProperty("libelle")
    private String sourceLabel;
    private String description;
    @JsonProperty("debut")
    private LocalDate start;
    @JsonProperty("fin")
    private LocalDate end;
    @JsonProperty("typeEntite")
    private String sourceEntityType;
    @JsonProperty("typeRecodage")
    private RecodeType recodeType;
    @JsonProperty("fichiers")
    private List<SourceFileDto> files;
    @JsonProperty("modalites")
    private List<ModalityDto> modalityDtoList;
    @JsonProperty("variableOperationnelleLinks")
    private List<OperationalLinksDto> operationalLinks;
    private int targetVariableId;
    private String targetSystem;
    private String targetEntityType;
    private String targetLabel;
}
