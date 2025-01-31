package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model;

import fr.mediametrie.panel.transverse.pivotpanel.requester.external.dto.RDMVariable;
import fr.mediametrie.panel.transverse.pivotpanel.translator.external.dto.PivotDto;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

/**
 * Translation context
 */
@Data
public class TranslationContext {
    private MultipartFile file;
    private String source;
    private Map<String, List<PivotDto>> result;
    private List<String[]> rows;
    private Map<String, RDMVariable> variableMap;
    private String[] headers;
    private List<String> warnings;

}
