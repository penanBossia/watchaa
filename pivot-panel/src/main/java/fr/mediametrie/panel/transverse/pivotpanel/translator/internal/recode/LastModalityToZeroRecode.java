package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.recode;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ModalityDto;
import org.apache.commons.collections4.CollectionUtils;

import java.util.List;
import java.util.Optional;

public class LastModalityToZeroRecode implements Recode {

    private static final String ZERO_VALUE = "0";

    @Override
    public String recode(String value, List<ModalityDto> modalities) {
        if (CollectionUtils.isEmpty(modalities)) {
            return value;
        }
        Optional<Integer> max = modalities.stream().map(ModalityDto::getNumber).max(Integer::compareTo);
        if (max.isPresent() && max.get().toString().equals(value)) {
            return ZERO_VALUE;
        }
        return value;
    }
}
