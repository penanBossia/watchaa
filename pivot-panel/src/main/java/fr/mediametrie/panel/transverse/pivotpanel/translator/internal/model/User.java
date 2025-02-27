package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "APP_USER")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String password;
    private String roles; // Comma-separated roles
}
