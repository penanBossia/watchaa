package fr.mediametrie.panel.transverse.pivotpanel.requester.internal.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import fr.mediametrie.mediamat.rdm.variablequestionnaire.VariableQuestionnaireDTO;
import fr.mediametrie.panel.transverse.pivotpanel.requester.internal.model.PaginatedResponse;
import fr.mediametrie.panel.transverse.pivotpanel.requester.internal.model.RDMSimulatorResponse;
import fr.mediametrie.panel.transverse.pivotpanel.requester.internal.model.VariableAnimation;
import fr.mediametrie.panel.transverse.pivotpanel.requester.internal.model.VariableGpan;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Slf4j
@Profile("requester-simulator")
@RequiredArgsConstructor
@RestController
@RequestMapping("/requester-simulator")
public class SimulatorController {

    private final ObjectMapper mapper;
    private final RDMSimulatorResponse response = new RDMSimulatorResponse();

    @GetMapping("/questionnaire-api")
    public ResponseEntity<PaginatedResponse<VariableQuestionnaireDTO>> getVariableQuestionnaireApi() {
        return ResponseEntity.ok(response.getVariablesQuestionnaire());
    }

    @GetMapping("/gpan-api")
    public ResponseEntity<PaginatedResponse<VariableGpan>> getVariableGpanApi() {
        return ResponseEntity.ok(response.getVariablesGpan());
    }

    @GetMapping("/animation-api")
    public ResponseEntity<PaginatedResponse<VariableAnimation>> getVariableAnimationApi() {
        return ResponseEntity.ok(response.getVariablesAnimation());
    }

    @PostMapping(value = "/questionnaire-api", consumes = "multipart/form-data")
    public ResponseEntity<String> postVariableQuestionnaireApi(@RequestParam("file") MultipartFile file) {
        try {
            PaginatedResponse<VariableQuestionnaireDTO> variableQs = mapper.readValue(file.getBytes(), new TypeReference<>() {
            });
            response.setVariablesQuestionnaire(variableQs);
            return ResponseEntity.ok("Fichier de variables questionnaire traité avec succès");
        } catch (IOException e) {
            log.error("Erreur lors de la lecture du fichier", e);
            return ResponseEntity.badRequest().body("Erreur lors de la lecture du fichier");
        }
    }

    @PostMapping(value = "/gpan-api", consumes = "multipart/form-data")
    public ResponseEntity<String> postVariableGpanApi(@RequestParam("file") MultipartFile file) {
        try {
            PaginatedResponse<VariableGpan> variableGpans = mapper.readValue(file.getBytes(), new TypeReference<>() {});
            response.setVariablesGpan(variableGpans);
            return ResponseEntity.ok("Fichier de variables Gpan traité avec succès");
        } catch (IOException e) {
            log.error("Erreur lors de la lecture du fichier", e);
            return ResponseEntity.badRequest().body("Erreur lors de la lecture du fichier");
        }
    }

    @PostMapping(value = "/animation-api", consumes = "multipart/form-data")
    public ResponseEntity<String> postVariableAnimationApi(@RequestParam("file") MultipartFile file) {
        try {
            PaginatedResponse<VariableAnimation> variableAnimations = mapper.readValue(file.getBytes(), new TypeReference<>() {});
            response.setVariablesAnimation(variableAnimations);
            return ResponseEntity.ok("Fichier de variables animation traité avec succès");
        } catch (IOException e) {
            log.error("Erreur lors de la lecture du fichier", e);
            return ResponseEntity.badRequest().body("Erreur lors de la lecture du fichier");
        }
    }
}
