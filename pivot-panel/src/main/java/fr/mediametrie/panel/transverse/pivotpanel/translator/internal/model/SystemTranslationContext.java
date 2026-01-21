package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.DictionaryKey;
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
    private Map<DictionaryKey, RDMVariableDto> dictionnaryMap;

    /**
     * Recherche un RDMVariableDto par sourceLabel.
     * La recherche se fait parmi les entrées correspondant au sourceSystem du contexte.
     *
     * @param sourceLabel le libellé source de la variable
     * @return le RDMVariableDto correspondant, ou null si non trouvé
     */
    public RDMVariableDto findBySourceLabel(String sourceLabel) {
        if (dictionnaryMap == null || sourceSystem == null) {
            return null;
        }
        String sourceSystemName = sourceSystem.name();
        return dictionnaryMap.entrySet().stream()
                .filter(entry -> entry.getKey().getSourceLabel().equals(sourceLabel)
                        && entry.getKey().getSourceSystem().equals(sourceSystemName))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElse(null);
    }

    /**
     * Recherche un RDMVariableDto par sourceLabel et sourceEntityType.
     * La recherche se fait parmi les entrées correspondant au sourceSystem du contexte.
     *
     * @param sourceLabel le libellé source de la variable
     * @param sourceEntityType le type d'entité source
     * @return le RDMVariableDto correspondant, ou null si non trouvé
     */
    public RDMVariableDto findBySourceLabelAndEntityType(String sourceLabel, String sourceEntityType) {
        if (dictionnaryMap == null || sourceSystem == null) {
            return null;
        }
        DictionaryKey key = new DictionaryKey(sourceLabel, sourceEntityType, sourceSystem.name());
        return dictionnaryMap.get(key);
    }
}
