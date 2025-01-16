package fr.mediametrie.panel.transverse.pivotpanel.adapters.web;

import fr.mediametrie.panel.transverse.pivotpanel.domain.translator.FileTranslatorUseCase;
import fr.mediametrie.panel.transverse.pivotpanel.domain.model.PivotObject;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/files")
public class FileRestController {

    private final FileTranslatorUseCase fileTranslatorUseCase;

    @PostMapping("/process")
    public ResponseEntity<PivotObject> processFile(@RequestBody String filePath) {
        return ResponseEntity.ok(fileTranslatorUseCase.processFile(filePath));
    }
}
