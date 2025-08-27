package fr.mediametrie.panel.transverse.pivotpanel.requester.internal.configuration;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "requester.rdm")
public class RDMConfigProperties {
    private String baseUrl;
    private String variableOperationnelleUrl;
    private String username;
    private String password;
    private int size;
}