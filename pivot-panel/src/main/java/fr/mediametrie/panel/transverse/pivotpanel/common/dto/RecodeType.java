package fr.mediametrie.panel.transverse.pivotpanel.common.dto;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

@JsonDeserialize(using = RecodeTypeDeserializer.class)
public enum RecodeType {
    DERNIERE_MODALITE_A_ZERO,
    PANEL,
    NUMERO_EN_LETTRE,
    NO_RECODE
}
