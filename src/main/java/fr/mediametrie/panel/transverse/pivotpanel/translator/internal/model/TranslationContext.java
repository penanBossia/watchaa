package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.*;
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
    private CSVFileDto csvFileDto;
    private String source;
    private String vague;
    private Map<String, RDMVariableDto> variableMap;
    private List<ControlDto> controlDtoList;
    private List<PivotDto> pivotDtoList;
    private PivotGPANEvent pivotGPANEvent;
    private PivotSFEvent pivotSFEvent;

}
