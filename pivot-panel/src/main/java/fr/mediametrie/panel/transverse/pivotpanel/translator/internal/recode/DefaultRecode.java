package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.recode;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ModalityDto;

import java.util.List;

public class DefaultRecode implements Recode{
    @Override public String recode(String value, List<ModalityDto> modalities) {
        return value;
    }
}
