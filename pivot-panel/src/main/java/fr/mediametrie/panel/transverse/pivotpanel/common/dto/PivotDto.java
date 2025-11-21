package fr.mediametrie.panel.transverse.pivotpanel.common.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.ArrayList;
import java.util.List;


@AllArgsConstructor
@EqualsAndHashCode
@Getter
@NoArgsConstructor
@Setter
@ToString
public class PivotDto {
    private String idFoyer;
    private String idFoyerSF;
    private List<PivotObject> objects = new ArrayList<>();


    @AllArgsConstructor
    @EqualsAndHashCode
    @Getter
    @NoArgsConstructor
    @Setter
    @ToString
    public static class PivotObject {
        private String id;
        private String table;
        private List<Variable> variables;
    }


    @AllArgsConstructor
    @EqualsAndHashCode
    @Getter
    @NoArgsConstructor
    @Setter
    @ToString
    public static class Variable {
        private String field;
        private String value;
        @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
        private String destination;

        public Variable(String field, String value) {
            this.field = field;
            this.value = value;
        }
    }
}
