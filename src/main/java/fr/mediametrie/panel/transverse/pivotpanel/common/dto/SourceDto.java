package fr.mediametrie.panel.transverse.pivotpanel.common.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class SourceDto {

    @JsonProperty("libelleVoxco")
    private String labelVOXCO;
    @JsonProperty("obligatoire")
    private boolean isMandatory;
    @JsonProperty("fichier")
    private List<String> files;
    @JsonProperty("modalites")
    private List<ModalityDto> modalityDtoList;
}
