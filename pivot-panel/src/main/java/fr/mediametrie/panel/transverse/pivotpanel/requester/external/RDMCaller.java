package fr.mediametrie.panel.transverse.pivotpanel.requester.external;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.requester.internal.configuration.RDMConfigProperties;
import fr.mediametrie.panel.transverse.pivotpanel.requester.internal.model.PaginatedResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Slf4j
@RequiredArgsConstructor
public class RDMCaller implements RDMCallerInterface {

    private final RDMConfigProperties requesterProperties;
    private final RestClient restClient;

    /**
     * @param source le type de fichier CATI / CAWI
     * @param vague  la vague du recensement 25V1 / 24V2...
     * @return Récupère la liste des variables de type QUESTIONNAIRE dans RDM
     */
    @Override
    public List<RDMVariableDto> callVariableQuestionnaireApi(String source, String vague) {
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(requesterProperties.getVariableOperationnelleUrl())
                .queryParam("libelleFichier", source)
                .queryParam("libelleVague", vague)
                .queryParam("typesSysteme", Constants.TYPE_SYSTEM_QUESTIONNAIRE)
                .queryParam("withVariableOperationnelleLinks", true);

        return this.callApi(builder, new ParameterizedTypeReference<>() {});
    }

    @Override
    public List<RDMVariableDto> callVariableForSystem(String system) {
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(requesterProperties.getVariableOperationnelleUrl())
                .queryParam("typesSysteme", system)
                .queryParam("withVariableOperationnelleLinks", true);

        return this.callApi(builder, new ParameterizedTypeReference<>() {});
    }

    /**
     * @param ids la liste des dds de variables à récupérer
     * @return la liste des variables dont les ids sont passés en paramètre
     */
    @Override
    public List<RDMVariableDto> callVariableQuestionnaireApi(List<Integer> ids) {
        UriComponentsBuilder builder =
                UriComponentsBuilder.fromUriString(requesterProperties.getVariableOperationnelleUrl());
        ids.forEach(id -> builder.queryParam("ids", id));

        return this.callApi(builder, new ParameterizedTypeReference<>() {});
    }

    private <T> List<T> callApi(UriComponentsBuilder uriBuilder,
                                ParameterizedTypeReference<PaginatedResponse<T>> typeReference) {
        List<T> allResults = new ArrayList<>();
        int page = 0;
        boolean hasMoreResults;

        uriBuilder.queryParam("size", requesterProperties.getSize());

        do {
            uriBuilder.queryParam("page", page);
            PaginatedResponse<T> response =
                    restClient.get()
                            .uri(uriBuilder.build().toUri())
                            .accept(MediaType.APPLICATION_JSON)
                            .retrieve()
                            .body(typeReference);

            if (Objects.nonNull(response)) {
                allResults.addAll(response.getContent());
                hasMoreResults = page++ < response.getPage().getTotalPages() - 1;
            } else {
                hasMoreResults = false;
            }
        } while (hasMoreResults);

        return allResults;
    }
}
