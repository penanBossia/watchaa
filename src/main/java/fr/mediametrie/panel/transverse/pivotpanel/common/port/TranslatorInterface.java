package fr.mediametrie.panel.transverse.pivotpanel.common.port;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ResponseDto;
import org.springframework.web.multipart.MultipartFile;

public interface TranslatorInterface {

    ResponseDto translate(MultipartFile file, String source);
}
