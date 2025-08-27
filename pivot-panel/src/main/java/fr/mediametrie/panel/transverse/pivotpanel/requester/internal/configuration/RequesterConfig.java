package fr.mediametrie.panel.transverse.pivotpanel.requester.internal.configuration;

import fr.mediametrie.panel.transverse.pivotpanel.requester.external.RDMCaller;
import fr.mediametrie.panel.transverse.pivotpanel.requester.external.RDMCallerInterface;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.support.BasicAuthenticationInterceptor;
import org.springframework.web.client.RestClient;

@Configuration
public class RequesterConfig {

    @Bean
    public RDMCallerInterface rdmCaller(RDMConfigProperties rdmConfigProperties) {
        // Risque de changer le mode d'authentification
        BasicAuthenticationInterceptor interceptor = new BasicAuthenticationInterceptor(
                rdmConfigProperties.getUsername(),
                rdmConfigProperties.getPassword()
        );
        return new RDMCaller(rdmConfigProperties, restClient(interceptor, rdmConfigProperties));
    }

    public RestClient restClient(ClientHttpRequestInterceptor interceptor, RDMConfigProperties properties) {
        return RestClient.builder()
                .baseUrl(properties.getBaseUrl())
                .requestInterceptor(interceptor)
                .build();
    }
}