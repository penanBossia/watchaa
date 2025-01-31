package fr.mediametrie.panel.transverse.pivotpanel.translator;

import fr.mediametrie.panel.transverse.pivotpanel.translator.external.dto.ResponseDto;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import static fr.mediametrie.panel.transverse.pivotpanel.translator.internal.configuration.ModuleConstants.*;

@RequiredArgsConstructor
@RestController
@RequestMapping(API_VERSION_PREFIX + TRANSLATOR_URI)
public class TranslatorControler {

    private final TranslatorInterface translatorService;

    @PreAuthorize("hasRole('PIVOT_ADMIN')")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = MESSAGE_200),
            @ApiResponse(responseCode = "400", description = MESSAGE_400)
    })
    @PostMapping(TRANSLATOR_PROCESS_FILES_URI )
    public ResponseEntity<?> processFile(@RequestParam("file") MultipartFile file, @RequestParam("typeFichier") String typeFichier) {
        ResponseDto response = translatorService.translate(file, typeFichier);
        if (CollectionUtils.isEmpty(response.getWarnings())) {
            return ResponseEntity.ok(response);
        }

        return ResponseEntity.status(HttpStatus.PARTIAL_CONTENT).body(response);
    }
}
