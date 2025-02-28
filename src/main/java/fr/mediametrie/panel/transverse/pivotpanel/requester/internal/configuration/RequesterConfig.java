package fr.mediametrie.panel.transverse.pivotpanel.requester.internal.configuration;

import fr.mediametrie.panel.transverse.pivotpanel.requester.external.RDMCaller;
import fr.mediametrie.panel.transverse.pivotpanel.requester.external.RDMCallerInterface;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.support.BasicAuthenticationInterceptor;
import org.springframework.web.client.RestClient;

@Configuration
public class RequesterConfig {

    @Bean
    @Profile("requester-simulator")
    public RDMCallerInterface rdmCallerSimulator(SimulatorConfigProperties simulatorConfigProperties) {
        BasicAuthenticationInterceptor interceptor = new BasicAuthenticationInterceptor(
                simulatorConfigProperties.getUsername(),
                simulatorConfigProperties.getPassword()
        );
        return new RDMCaller(simulatorConfigProperties, restClient(interceptor, simulatorConfigProperties));
    }

    @Bean
    @Profile("requester-rdm")
    public RDMCallerInterface rdmCaller(RDMConfigProperties rdmConfigProperties) {
        // Risque de changer le mode d'authentification
        BasicAuthenticationInterceptor interceptor = new BasicAuthenticationInterceptor(
                rdmConfigProperties.getUsername(),
                rdmConfigProperties.getPassword()
        );
        return new RDMCaller(rdmConfigProperties, restClient(interceptor, rdmConfigProperties));
    }

    public RestClient restClient(ClientHttpRequestInterceptor interceptor, RequesterProperties properties) {
        return RestClient.builder()
                .baseUrl(properties.getBaseUrl())
                .requestInterceptor(interceptor)
                .build();
    }
}