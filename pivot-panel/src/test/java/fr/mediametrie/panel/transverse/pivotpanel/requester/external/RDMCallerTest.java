package fr.mediametrie.panel.transverse.pivotpanel.requester.external;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import com.github.tomakehurst.wiremock.core.WireMockConfiguration;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.requester.internal.configuration.RDMConfigProperties;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class RDMCallerTest {

    private WireMockServer wireMockServer;
    private RDMCaller rdmCaller;

    @BeforeEach
    public void setUp() {
        wireMockServer = new WireMockServer(WireMockConfiguration.options().dynamicPort());
        wireMockServer.start();

        RDMConfigProperties requesterProperties = new RDMConfigProperties();
        requesterProperties.setVariableOperationnelleUrl("http://localhost:" + wireMockServer.port() + "/variable");
        requesterProperties.setSize(3);

        RestClient restClient = RestClient.create();

        rdmCaller = new RDMCaller(requesterProperties, restClient);
    }

    @AfterEach
    public void tearDown() {
        wireMockServer.stop();
    }

    @Test
    void callVariableQuestionnaireApi() {
        // given
        String firstPage = """
                {
                  "content": [
                    {
                       "id": 1,
                       "libelle": "Age",
                       "description": "Âge du répondant en années",
                       "format": "NUMERIC",
                       "typeEntite": "INDIVIDU",
                       "typeRecodage": "DERNIERE_MODALITE_A_ZERO",
                       "recodageNull": null,
                       "typeSysteme": "QUESTIONNAIRE",
                       "debut": "2023-01-01",
                       "fin": "2023-12-31",
                       "modalites": [],
                       "fichiers": [],
                       "vagues": [],
                       "idVariable": 101,
                       "variableOperationnelleLinks": []
                    },
                    {
                       "id": 2,
                       "libelle": "Sexe",
                       "description": "Sexe biologique du répondant",
                       "format": "CHAR",
                       "typeEntite": "INDIVIDU",
                       "typeRecodage": "PANEL",
                       "recodageNull": "N/A",
                       "typeSysteme": "QUESTIONNAIRE",
                       "debut": "2022-01-01",
                       "fin": "2025-01-01",
                       "modalites": [],
                       "fichiers": [],
                       "vagues": [],
                       "idVariable": 102,
                       "variableOperationnelleLinks": []
                    },
                    {
                       "id": 3,
                       "libelle": "Région",
                       "description": "Région administrative du répondant",
                       "format": "STRING",
                       "typeEntite": "FOYER",
                       "typeRecodage": "PANEL",
                       "recodageNull": null,
                       "typeSysteme": "QUESTIONNAIRE",
                       "debut": "2021-06-01",
                       "fin": null,
                       "modalites": [],
                       "fichiers": [],
                       "vagues": [],
                       "idVariable": 103,
                       "variableOperationnelleLinks": []
                    }
                  ],
                  "page": { "number": 0, "totalPages": 2, "totalElements": 4, "size": 3 }
                }
                """;

        String secondPage = """
                {
                  "content": [
                    {
                         "id": 4,
                         "libelle": "Revenu",
                         "description": "Revenu mensuel du ménage",
                         "format": "DECIMAL",
                         "typeEntite": "FOYER",
                         "typeRecodage": "NUMERO_EN_LETTRE",
                         "recodageNull": "0",
                         "typeSysteme": "QUESTIONNAIRE",
                         "debut": "2020-01-01",
                         "fin": "2024-12-31",
                         "modalites": [],
                         "fichiers": [],
                         "vagues": [],
                         "idVariable": 104,
                         "variableOperationnelleLinks": []
                    }
                  ],
                  "page": { "number": 1, "totalPages": 2, "totalElements": 4, "size": 1 }
                }
                """;

        wireMockServer.stubFor(WireMock.get(WireMock.urlPathEqualTo("/variable"))
                .withQueryParam("libelleFichier", WireMock.equalTo("CATI"))
                .withQueryParam("libelleVague", WireMock.equalTo("25V1"))
                .withQueryParam("typesSysteme", WireMock.equalTo(Constants.TYPE_SYSTEM_QUESTIONNAIRE))
                .withQueryParam("withVariableOperationnelleLinks", WireMock.equalTo("true"))
                .withQueryParam("page", WireMock.equalTo("0"))
                .willReturn(WireMock.aResponse().
                        withHeader("Content-Type", MediaType.APPLICATION_JSON_VALUE)
                        .withBody(firstPage))
        );

        wireMockServer.stubFor(WireMock.get(WireMock.urlPathEqualTo("/variable"))
                .withQueryParam("libelleFichier", WireMock.equalTo("CATI"))
                .withQueryParam("libelleVague", WireMock.equalTo("25V1"))
                .withQueryParam("typesSysteme", WireMock.equalTo(Constants.TYPE_SYSTEM_QUESTIONNAIRE))
                .withQueryParam("withVariableOperationnelleLinks", WireMock.equalTo("true"))
                .withQueryParam("page", WireMock.equalTo("1"))
                .willReturn(WireMock.aResponse()
                        .withHeader("Content-Type", MediaType.APPLICATION_JSON_VALUE)
                        .withBody(secondPage))
        );

        // when
        List<RDMVariableDto> result = rdmCaller.callVariableQuestionnaireApi("CATI", "25V1");

        // then
        assertNotNull(result);
        assertEquals(4, result.size());
        assertEquals("Age", result.get(0).getSourceLabel());
        assertEquals("Sexe", result.get(1).getSourceLabel());
        assertEquals("Région", result.get(2).getSourceLabel());
        assertEquals("Revenu", result.get(3).getSourceLabel());

    }

    @Test
    void testCallVariableQuestionnaireApi() {
        // given
        List<Integer> ids = List.of(1, 4);

        String page = """
                {
                  "content": [
                    {
                       "id": 1,
                       "libelle": "Age",
                       "description": "Âge du répondant en années",
                       "format": "NUMERIC",
                       "typeEntite": "INDIVIDU",
                       "typeRecodage": "DERNIERE_MODALITE_A_ZERO",
                       "recodageNull": null,
                       "typeSysteme": "QUESTIONNAIRE",
                       "debut": "2023-01-01",
                       "fin": "2023-12-31",
                       "modalites": [],
                       "fichiers": [],
                       "vagues": [],
                       "idVariable": 101,
                       "variableOperationnelleLinks": []
                    },
                    {
                         "id": 4,
                         "libelle": "Revenu",
                         "description": "Revenu mensuel du ménage",
                         "format": "DECIMAL",
                         "typeEntite": "FOYER",
                         "typeRecodage": "NUMERO_EN_LETTRE",
                         "recodageNull": "0",
                         "typeSysteme": "QUESTIONNAIRE",
                         "debut": "2020-01-01",
                         "fin": "2024-12-31",
                         "modalites": [],
                         "fichiers": [],
                         "vagues": [],
                         "idVariable": 104,
                         "variableOperationnelleLinks": []
                    }
                  ],
                  "page": { "number": 0, "totalPages": 1, "totalElements": 2, "size": 2 }
                }
                """;

        wireMockServer.stubFor(WireMock.get(WireMock.urlPathEqualTo("/variable"))
                        .withQueryParam("ids", WireMock.equalTo("1"))
                        .withQueryParam("ids", WireMock.equalTo("4"))
                        .withQueryParam("page", WireMock.equalTo("0"))
                        .willReturn(WireMock.aResponse().
                                withHeader("Content-Type", MediaType.APPLICATION_JSON_VALUE)
                                .withBody(page))
        );

        // when
        List<RDMVariableDto> result = rdmCaller.callVariableQuestionnaireApi(ids);


        // then
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("INDIVIDU", result.get(0).getSourceEntityType());
        assertEquals("FOYER", result.get(1).getSourceEntityType());
    }

    @Test
    void testNullResponseWhenCallVariableQuestionnaireApi() {
        // given
        List<Integer> ids = List.of(1, 4);

        wireMockServer.stubFor(WireMock.get(WireMock.urlPathEqualTo("/variable"))
                        .withQueryParam("ids", WireMock.equalTo("1"))
                        .withQueryParam("ids", WireMock.equalTo("4"))
                        .withQueryParam("page", WireMock.equalTo("0"))
                        .willReturn(WireMock.aResponse().
                                withHeader("Content-Type", MediaType.APPLICATION_JSON_VALUE)
                                .withBody((String) null))
        );

        // when
        List<RDMVariableDto> result = rdmCaller.callVariableQuestionnaireApi(ids);

        // then
        assertEquals(0, result.size());
    }
}