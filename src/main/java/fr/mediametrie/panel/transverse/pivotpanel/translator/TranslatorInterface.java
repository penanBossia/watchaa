package fr.mediametrie.panel.transverse.pivotpanel.translator;

import fr.mediametrie.panel.transverse.pivotpanel.translator.external.dto.ResponseDto;
import org.springframework.web.multipart.MultipartFile;

public interface TranslatorInterface {

    ResponseDto translate(MultipartFile file, String source);
}
