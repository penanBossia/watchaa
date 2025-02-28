package fr.mediametrie.panel.transverse.pivotpanel.requester.external;

import fr.mediametrie.mediamat.rdm.variablequestionnaire.VariableQuestionnaireDTO;
import fr.mediametrie.panel.transverse.pivotpanel.requester.internal.configuration.RequesterProperties;
import fr.mediametrie.panel.transverse.pivotpanel.requester.internal.model.PaginatedResponse;
import fr.mediametrie.panel.transverse.pivotpanel.requester.internal.model.VariableAnimation;
import fr.mediametrie.panel.transverse.pivotpanel.requester.internal.model.VariableGpan;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
public class RDMCaller implements RDMCallerInterface {

    private final RequesterProperties requesterProperties;
    private final RestClient restClient;

    @Override
    public List<VariableQuestionnaireDTO> callVariableQuestionnaireApi(String source, String wave) {
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(requesterProperties.getVariableQuestionnaireApi())
                .queryParam("source", source)
                .queryParam("wave", wave);

        return this.callApi(builder, new ParameterizedTypeReference<PaginatedResponse<VariableQuestionnaireDTO>>() {});
    }

    @Override
    public List<VariableGpan> callVariableGpanApi(List<Integer> ids) {
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(requesterProperties.getVariableGpanApi());
        ids.forEach(id -> builder.queryParam("ids", id));

        return this.callApi(builder, new ParameterizedTypeReference<PaginatedResponse<VariableGpan>>() {});
    }

    @Override
    public List<VariableAnimation> callVariableAnimationApi(List<Integer> ids) {
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(requesterProperties.getVariableAnimationApi());
        ids.forEach(id -> builder.queryParam("ids", id));

        return this.callApi(builder, new ParameterizedTypeReference<PaginatedResponse<VariableAnimation>>() {});
    }

    private <T> List<T> callApi(UriComponentsBuilder uriBuilder, ParameterizedTypeReference<PaginatedResponse<T>> typeReference) {
        List<T> allResults = new ArrayList<>();
        int page = 0;
        boolean hasMoreResults;

        uriBuilder.queryParam("page", 0)
                .queryParam("size", requesterProperties.getSize());

        do {
            PaginatedResponse<T> response = restClient.get().uri(uriBuilder.build().toUri()).retrieve().body(typeReference);
            List<T> pageResults = response.getContent();
            allResults.addAll(pageResults);
            hasMoreResults = page++ < response.getPage().getTotalPages() - 1;
        } while (hasMoreResults);

        return allResults;
    }
}
