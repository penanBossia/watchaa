package fr.mediametrie.panel.transverse.pivotpanel.common.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class ModalityDto {

    private int id;
    @JsonProperty("libelle")
    private String label;
    @JsonProperty("numero")
    private int number;
}
