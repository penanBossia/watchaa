package fr.mediametrie.panel.transverse.pivotpanel.common.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class RDMVariableDto {

    private int id;
    @JsonProperty("libelleCourt")
    private String shortLabel;
    @JsonProperty("libelleLong")
    private String longLabel;
    private String debut;
    private String fin;
    @JsonProperty("typeEntite")
    private String entityType;
    private String destination;
    private SourceDto source;
    @JsonProperty("typeRecode")
    private RecodeType recodeType;
}
