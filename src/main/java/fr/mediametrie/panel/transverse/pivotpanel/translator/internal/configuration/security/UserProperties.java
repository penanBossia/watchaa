package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.configuration.security;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Data
@Configuration
@ConfigurationProperties(prefix = "application.security")
public class UserProperties {
    private List<User> users;

    @Data
    public static class User {
        private String username;
        private String password;
        private String roles;
    }
}
