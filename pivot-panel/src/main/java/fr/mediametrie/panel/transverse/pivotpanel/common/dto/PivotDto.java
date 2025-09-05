package fr.mediametrie.panel.transverse.pivotpanel.common.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
public class PivotDto {
    private String idFoyer;
    private String idFoyerSF;
    private String idFoyerPanelisteSF;
    private String typePanel;
    private List<Variable> variables = new ArrayList<>();
    private List<PivotIndividuDto> individus = new ArrayList<>();
    private List<PivotEquipementDto> equipements = new ArrayList<>();



    @Data
    @NoArgsConstructor
    public static class PivotIndividuDto {
        private String idIndividuSF;
        private String idIndividuPanelisteSF;
        private Boolean paneliste;
        private List<Variable> variables = new ArrayList<>();

    }

    @Data
    @NoArgsConstructor
    public static class PivotEquipementDto {
        private String id;
        private List<Variable> variables = new ArrayList<>();
    }

    @Data
    @AllArgsConstructor
    @EqualsAndHashCode
    @NoArgsConstructor
    public static class Variable {
        private String field;
        private String value;
        private String table;
        private String destination;
    }
}
