package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.TypeSystem;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class SystemTranslationContext {
    private TypeSystem sourceSystem;
    private TypeSystem targetSystem;
    private List<PivotDto> sourcePivots;
    private List<PivotDto> targetPivots;
    private Map<String, String> labelsMap;
    private Map<String, RDMVariableDto> dictionnaryMap;
}
