package fr.mediametrie.panel.transverse.pivotpanel.translator;

import fr.mediametrie.panel.transverse.pivotpanel.translator.externel.dto.PivotDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/files")
public class TranslatorControler {

    private final TranslatorInterface translatorService;

    @PostMapping("/process")
    public ResponseEntity<PivotDto> processFile(@RequestBody String filePath) {
        return ResponseEntity.ok(translatorService.translate(filePath));
    }
}
