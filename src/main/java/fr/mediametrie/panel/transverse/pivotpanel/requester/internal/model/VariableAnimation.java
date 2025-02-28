package fr.mediametrie.panel.transverse.pivotpanel.requester.internal.model;

import lombok.Data;

import java.time.LocalDate;

@Data
public class VariableAnimation {
    private Integer id;
    private String libelle;
    private String description;
    private LocalDate debut;
    private LocalDate fin;
}
