package fr.mediametrie.panel.transverse.pivotpanel.common.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Builder
@Data
public class RDMVariableDto {

    private String id;
    @JsonProperty("libelle")
    private String label;
    private String description;
    @JsonProperty("debut")
    private LocalDate start;
    @JsonProperty("fin")
    private LocalDate end;
    @JsonProperty("typeEntite")
    private String entityType;
    @JsonProperty("typeRecode")
    private RecodeType recodeType;
    private String destination;
    @JsonProperty("fichiers")
    private List<SourceFileDto> files;
    @JsonProperty("modalites")
    private List<ModalityDto> modalityDtoList;
}
