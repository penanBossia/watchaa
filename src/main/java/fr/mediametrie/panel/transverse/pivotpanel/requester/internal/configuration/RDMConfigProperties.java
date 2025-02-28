package fr.mediametrie.panel.transverse.pivotpanel.requester.internal.configuration;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "requester.rdm")
public class RDMConfigProperties extends RequesterProperties {}