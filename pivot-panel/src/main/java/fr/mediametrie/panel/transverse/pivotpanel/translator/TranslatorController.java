package fr.mediametrie.panel.transverse.pivotpanel.translator;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ResponseDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.TypeSystem;
import fr.mediametrie.panel.transverse.pivotpanel.common.port.TranslatorInterface;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.ControleCsvWritter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

import static fr.mediametrie.panel.transverse.pivotpanel.common.ModuleConstants.*;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;
import static org.springframework.http.MediaType.MULTIPART_FORM_DATA_VALUE;

@RequiredArgsConstructor
@RestController
@RequestMapping(API_VERSION_PREFIX + TRANSLATOR_URI)
public class TranslatorController {

    private final TranslatorInterface translatorService;
    private final ControleCsvWritter controleCsvWritter;

    @ApiResponses({
            @ApiResponse(responseCode = "200", description = MESSAGE_200),
            @ApiResponse(responseCode = "400", description = MESSAGE_400)
    })
    @PostMapping(value = TRANSLATOR_PROCESS_FILES_URI, consumes = "multipart/form-data", produces = "text/csv")
    public void processFile(@RequestParam("file") MultipartFile file, @RequestParam("source") String source,
                            HttpServletResponse response) throws IOException {

        ResponseDto dto = translatorService.formTranslate(file, source);
        response.setContentType("text/csv;charset=UTF-8");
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

    @ApiResponses({
            @ApiResponse(responseCode = "200", description = MESSAGE_200),
            @ApiResponse(responseCode = "400", description = MESSAGE_400)
    })
    @PostMapping(value = TRANSLATOR_FILES_TRANSFORM_URI, consumes = MULTIPART_FORM_DATA_VALUE, produces = APPLICATION_JSON_VALUE)
    public ResponseEntity<?> transformFile(@RequestParam("file") MultipartFile file, @RequestParam("source") String source) {

        ResponseDto dto = translatorService.formTranslate(file, source);
        return ResponseEntity.ok().body(dto);
    }

    @ApiResponses({
            @ApiResponse(responseCode = "200", description = MESSAGE_200),
            @ApiResponse(responseCode = "400", description = MESSAGE_400)
    })
    @PostMapping(value = TRANSLATOR_ANIMATION_PIVOT, consumes = APPLICATION_JSON_VALUE)
    public ResponseEntity<?> processIncomingPivotsFromSF(@RequestBody List<PivotDto> pivotDtoList) {

        List<PivotDto> response =  translatorService.systemTranslate(pivotDtoList, TypeSystem.ANIMATION, TypeSystem.GFR);
        return ResponseEntity.ok().body(response);
    }
}
