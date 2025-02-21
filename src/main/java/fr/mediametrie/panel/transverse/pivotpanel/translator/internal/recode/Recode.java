package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.recode;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ModalityDto;

import java.util.List;

public interface Recode {
    String recode(String value, List<ModalityDto> modalities);
}
