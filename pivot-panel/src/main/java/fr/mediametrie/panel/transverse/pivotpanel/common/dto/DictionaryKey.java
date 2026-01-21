package fr.mediametrie.panel.transverse.pivotpanel.common.dto;

import lombok.Value;

/**
 * Clé composite pour identifier une variable dans le dictionnaire RDM.
 * La clé est composée de :
 * - sourceLabel : le libellé source de la variable
 * - sourceEntityType : le type d'entité source
 * - sourceSystem : le système source
 */
@Value
public class DictionaryKey {
    String sourceLabel;
    String sourceEntityType;
    String sourceSystem;
}
