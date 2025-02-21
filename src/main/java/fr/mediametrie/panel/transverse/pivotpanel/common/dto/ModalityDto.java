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
    @JsonProperty("numeroModaliteSource")
    private int modalitySourceNumber;
    @JsonProperty("numeroModaliteDestination")
    private int modalityDestinationNumber;
}
