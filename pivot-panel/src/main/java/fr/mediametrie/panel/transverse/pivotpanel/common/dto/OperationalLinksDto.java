package fr.mediametrie.panel.transverse.pivotpanel.common.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class OperationalLinksDto {
    private int id;
    @JsonProperty("idVariableCible")
    private int targetvariableId;
    @JsonProperty("libelleVariableCible")
    private String targetVariableLabel;
    @JsonProperty("typeSystemeCible")
    private String targetSystem;
}
