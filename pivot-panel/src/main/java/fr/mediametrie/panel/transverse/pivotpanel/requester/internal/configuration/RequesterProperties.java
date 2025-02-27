package fr.mediametrie.panel.transverse.pivotpanel.requester.internal.configuration;

import lombok.Data;

@Data
public abstract class RequesterProperties {
    private String baseUrl;
    private String variableQuestionnaireApi;
    private String variableGpanApi;
    private String variableAnimationApi;
    private String username;
    private String password;
    private int size;
}
