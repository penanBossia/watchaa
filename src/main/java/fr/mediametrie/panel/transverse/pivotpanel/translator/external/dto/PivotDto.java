package fr.mediametrie.panel.transverse.pivotpanel.translator.external.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PivotDto {
    private String idPaneliste;
    private List<VariableDto> variablesFoyer;

    public void addVariable(VariableDto variableDto) {
        this.variablesFoyer.add(variableDto);
    }
}
