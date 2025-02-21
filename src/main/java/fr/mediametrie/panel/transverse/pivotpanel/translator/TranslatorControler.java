package fr.mediametrie.panel.transverse.pivotpanel.translator;

import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.ControleCsvWritter;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ResponseDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.port.TranslatorInterface;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;


import static fr.mediametrie.panel.transverse.pivotpanel.common.ModuleConstants.*;

@RequiredArgsConstructor
@RestController
@RequestMapping(API_VERSION_PREFIX + TRANSLATOR_URI)
public class TranslatorControler {

    private final TranslatorInterface translatorService;
    private final ControleCsvWritter controleCsvWritter;

    @PreAuthorize("hasRole('PIVOT_ADMIN')")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = MESSAGE_200),
            @ApiResponse(responseCode = "400", description = MESSAGE_400)
    })
    @PostMapping(value = TRANSLATOR_PROCESS_FILES_URI, consumes = "multipart/form-data", produces = "text/csv")
    public void processFile(@RequestParam("file") MultipartFile file, @RequestParam("source") String source, HttpServletResponse response) throws IOException {

        ResponseDto dto = translatorService.translate(file, source);
        response.setCharacterEncoding("UTF-8");
        ContentDisposition contentDisposition = ContentDisposition.builder("attachment")
                .filename("controls.csv")
                .build();
        response.setHeader("Content-Disposition", contentDisposition.toString());

        if (CollectionUtils.isEmpty(dto.getControlDtoList())) {
            response.setStatus(HttpStatus.OK.value());
            response.getWriter().write("La prise en charge du fichier est terminée, aucun contrôle n'a été détecté.");
            return;
        }

        response.setStatus(HttpStatus.PARTIAL_CONTENT.value());
        controleCsvWritter.writeControlesCsv(response.getWriter(), dto.getControlDtoList());
    }

    @PreAuthorize("hasRole('PIVOT_ADMIN')")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = MESSAGE_200),
            @ApiResponse(responseCode = "400", description = MESSAGE_400)
    })
    @PostMapping(value = TRANSLATOR_PROCESS_FILES_URI_EVENT, consumes = "multipart/form-data")
    public ResponseEntity<?> processAndGetEvents( @RequestParam("file") MultipartFile file,
                                                @RequestParam("source") String source) {

        ResponseDto response = translatorService.translate(file, source);
        final HttpStatus status;
        if (CollectionUtils.isEmpty(response.getControlDtoList())) {
            status = HttpStatus.OK;
        } else {
            status = HttpStatus.PARTIAL_CONTENT;
        }
        return ResponseEntity.status(status).body(response);
    }
}
