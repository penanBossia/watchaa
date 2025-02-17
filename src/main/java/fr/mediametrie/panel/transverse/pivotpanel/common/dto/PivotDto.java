package fr.mediametrie.panel.transverse.pivotpanel.common.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
public class PivotDto {
    private String id;
    private Map<String, PivotPropertyDto> properties;
    private List<PivotDto> children;

    public PivotDto(final String id) {
        this.id = id;
        this.properties = new HashMap<>();
    }
    public PivotDto(final String id, int childrenCount) {
        this.id = id;
        this.properties = new HashMap<>();
        this.children = new ArrayList<>(childrenCount);
        for (int i = 0; i < childrenCount; i++) {
            this.children.add(new PivotDto(id));
        }
    }
}
