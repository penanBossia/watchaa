package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model;

import fr.mediametrie.panel.transverse.pivotpanel.requester.external.dto.RDMVariable;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.CSVFile;
import fr.mediametrie.panel.transverse.pivotpanel.translator.external.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.Controle;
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
    private CSVFile csvFile;
    private String source;
    private Map<String, List<PivotDto>> result;
    private Map<String, RDMVariable> variableMap;
    private List<Controle> controles;

}
