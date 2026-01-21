package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.*;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Translation context
 */
@Data
public class TranslationContext {
    private MultipartFile file;
    private CSVFileDto csvFileDto;
    private String source;
    private String vague;
    private Map<DictionaryKey, RDMVariableDto> rdmDictionnaryMap;
    private List<ControlDto> controlDtoList = new ArrayList<>();
    private List<PivotDto> pivotDtoList = new ArrayList<>();
    private PivotGFREvent pivotGFREvent;
    private PivotANIMATIONEvent pivotANIMATIONEvent;
    private Map<String, Map<String,String>> dataMap;

    /**
     * Recherche un RDMVariableDto par sourceLabel.
     * La recherche se fait parmi les entrées correspondant au source du contexte.
     *
     * @param sourceLabel le libellé source de la variable
     * @return le RDMVariableDto correspondant, ou null si non trouvé
     */
    public RDMVariableDto findBySourceLabel(String sourceLabel) {
        if (rdmDictionnaryMap == null) {
            return null;
        }
        return rdmDictionnaryMap.entrySet().stream()
                .filter(entry -> entry.getKey().getSourceLabel().equals(sourceLabel)
                        && entry.getKey().getSourceSystem().equals(source))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElse(null);
    }

    /**
     * Recherche un RDMVariableDto par sourceLabel et sourceEntityType.
     * La recherche se fait parmi les entrées correspondant au source du contexte.
     *
     * @param sourceLabel le libellé source de la variable
     * @param sourceEntityType le type d'entité source
     * @return le RDMVariableDto correspondant, ou null si non trouvé
     */
    public RDMVariableDto findBySourceLabelAndEntityType(String sourceLabel, String sourceEntityType) {
        if (rdmDictionnaryMap == null) {
            return null;
        }
        DictionaryKey key = new DictionaryKey(sourceLabel, sourceEntityType, source);
        return rdmDictionnaryMap.get(key);
    }
}
