package fr.mediametrie.panel.transverse.pivotpanel.common.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class SourceFileDto {
    @JsonProperty("libelle")
    private String label;
    @JsonProperty("obligatoire")
    private boolean required;
}
