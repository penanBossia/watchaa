package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.recode;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ModalityDto;

import java.util.List;
import java.util.Optional;

public class LastModalityToZeroRecode implements Recode {

    private static final String ZERO_VALUE = "0";

    @Override public String recode( String value, List<ModalityDto> modalities) {
        Optional<Integer> max = modalities.stream().map(ModalityDto::getModalitySourceNumber).max(Integer::compareTo);
        if(max.isPresent() && max.get().toString().equals(value)){
            return ZERO_VALUE;
        }
        return value;
    }
}
