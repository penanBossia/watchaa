package fr.mediametrie.panel.transverse.pivotpanel.translator;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.wiremock.spring.EnableWireMock;

import java.io.InputStream;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ActiveProfiles(value = {"test"})
@SpringBootTest
@AutoConfigureMockMvc
@EnableWireMock
class TranslatorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    public static Stream<Arguments> createTestParamsFilenameErrors() {
        return Stream.of(Arguments.of("text/plain", "EXPORT_CATI1_MAL-FORMATTE.csv", "Le fichier doit être de type CSV"),
                Arguments.of("text/csv", "EXPORT_CATI1_MAL-FORMATTE.csv", "Le nom du fichier est mal formatté"));
    }

    public static Stream<Arguments> createTestParamsFileDataErrors() {
        return Stream.of(Arguments.of("EXPORT_CATI1_25V2_EMPTY.csv"),
                Arguments.of("EXPORT_CATI1_25V2_WITHOUT-DATA.csv"));
    }

    public static Stream<Arguments> createTestParamsFileHeadersErrors() {
        return Stream.of(Arguments.of("EXPORT_CATI1_25V2_CONTROL-IDPANELISTE.csv", """
                        CONTROLE_TYPE;VARIABLE;MESSAGE
                        FILE;IDPANELISTE;La variable IDPANELISTE n'existe pas dans le CSV
                        """),
                Arguments.of("EXPORT_CATI1_25V2_CONTROL-HEADERS.csv", """
                        CONTROLE_TYPE;VARIABLE;MESSAGE
                        FILE;ACT;La variable ACT présente dans le CSV, n'existe pas dans RDM
                        FILE;LIEN;La variable LIEN présente dans le CSV, n'existe pas dans RDM
                        FILE;LETTRE_IND;La variable LETTRE_IND présente dans RDM, n'existe pas dans le CSV
                        """)
        );
    }

    @ParameterizedTest
    @MethodSource("createTestParamsFilenameErrors")
    @WithMockUser(username = "test", roles = "ADMIN")
    void itShouldFailedToProcessFilesGivenScenario(String contentType, String filename, String expectedMessage) throws Exception {
        mockMvc.perform(MockMvcRequestBuilders
                .multipart("/api/v1/translator/files/process")
                .file(createMultipartFile(filename, contentType))
                .contentType("multipart/form-data").param("source", "CATI"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorMessage").value(expectedMessage));
    }

    @ParameterizedTest
    @MethodSource("createTestParamsFileDataErrors")
    @WithMockUser(username = "test", roles = "ADMIN")
    void itShouldFailedToProcessEmptyFile(String filename) throws Exception {
        mockMvc.perform(MockMvcRequestBuilders
                .multipart("/api/v1/translator/files/process")
                .file(createMultipartFile(filename, "text/csv"))
                .contentType("multipart/form-data")
                .param("source", "CATI"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorMessage").value("Le fichier est vide ou ne contient pas de données"));
    }

    @ParameterizedTest
    @MethodSource("createTestParamsFileHeadersErrors")
    @WithMockUser(username = "test", roles = "ADMIN")
    void itShouldProcessFileWithHeadersErrors(String filename, String controlsContent) throws Exception {

        mockMvc.perform(MockMvcRequestBuilders
                .multipart("/api/v1/translator/files/process")
                .file(createMultipartFile(filename, "text/csv"))
                .contentType("multipart/form-data").param("source", "CATI"))
                .andExpect(status().isPartialContent())
                .andExpect(header().string("Content-Type", "text/csv;charset=UTF-8"))
                .andExpect(header().string("Content-Disposition", "attachment; filename=\"controls.csv\""))
                .andExpect(content().string(controlsContent));
    }

    @Test
    @WithMockUser(username = "test", roles = "ADMIN")
    void itShouldProcessOkFile() throws Exception {

        mockMvc.perform(MockMvcRequestBuilders
                .multipart("/api/v1/translator/files/process")
                .file(createMultipartFile("EXPORT_CATI1_25V2_OK.csv", "text/csv"))
                .contentType("multipart/form-data").param("source", "CATI1"))
                .andExpect(status().isOk())
                .andExpect(header().string("Content-Type", "text/csv;charset=UTF-8"))
                .andExpect(header().string("Content-Disposition", "attachment; filename=\"controls.csv\""))
                .andExpect(content().string("La prise en charge du fichier est terminée, aucun contrôle n'a été détecté."));
    }


    @Test
    @WithMockUser(username = "test", roles = "ADMIN")
    void processFile() throws Exception {
        List<PivotDto> pivotDtos = readPivotsFromFile("files/SF_PIVOTS_FOR_TRANSLATION.json");
        List<PivotDto> expected = readPivotsFromFile("files/GFR_TRANSLATED_PIVOTS.json");
        ResultActions resultActions = mockMvc.perform(MockMvcRequestBuilders
                .post("/api/v1/translator/pivot-animation")
                .contentType("application/json")
                .content(new ObjectMapper().writeValueAsString(pivotDtos)))
                .andExpect(status().isOk());

        String responseBody = resultActions.andReturn().getResponse().getContentAsString();
        System.out.println(responseBody);
        List<PivotDto> actual = new ObjectMapper().readValue(responseBody, new TypeReference<>() {});
        assertEquals(expected, actual);
    }


    private MockMultipartFile createMultipartFile(String originalFilename, String contentType) throws Exception {
        if (Objects.isNull(originalFilename)) {
            return new MockMultipartFile("file", null, contentType, "null".getBytes());
        }
        ClassPathResource resource = new ClassPathResource("files/" + originalFilename);
        try (InputStream inputStream = resource.getInputStream()) {
            return new MockMultipartFile("file", originalFilename, contentType, inputStream.readAllBytes());
        }
    }

    private List<PivotDto> readPivotsFromFile(String resourcePath) throws Exception {
        try (InputStream inputStream = Thread.currentThread()
                .getContextClassLoader()
                .getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                throw new IllegalArgumentException("Resource not found: " + resourcePath);
            }
            return new ObjectMapper().readValue(inputStream, new TypeReference<>() {});
        }
    }
}