package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.configuration.security;

import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.User;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserProperties userProperties;

    @Bean
    public CommandLineRunner initUsers() {
        log.debug("Initializing users");
        return args -> userProperties.getUsers().forEach(userProp -> {
            User user = new User();
            user.setUsername(userProp.getUsername());
            user.setPassword(passwordEncoder.encode(userProp.getPassword()));
            user.setRoles(userProp.getRoles());
            userRepository.save(user);
        });
    }
}
