package fr.mediametrie.panel.transverse.pivotpanel.common.port;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ResponseDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.TypeSystem;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface TranslatorInterface {

    ResponseDto formTranslate(MultipartFile file, String source);

    List<PivotDto> systemTranslate(List<PivotDto> sourcePivots, TypeSystem sourceSystem, TypeSystem targetSystem);
}
