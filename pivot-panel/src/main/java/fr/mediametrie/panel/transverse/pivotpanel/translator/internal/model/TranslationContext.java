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
    private Map<String, RDMVariableDto> rdmDictionnaryMap;
    private List<ControlDto> controlDtoList = new ArrayList<>();
    private List<PivotDto> pivotDtoList = new ArrayList<>();
    private PivotGFREvent pivotGFREvent;
    private PivotANIMATIONEvent pivotANIMATIONEvent;
    private Map<String, Map<String,String>> dataMap;
}
