package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.recode;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ModalityDto;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public class NumberToLetterRecode implements Recode {

    private static Map<String, String> numberToLetterMap = Map.of(
            "1", "A",
            "2", "B",
            "3", "C",
            "4", "D",
            "5", "E",
            "6", "F",
            "7", "G",
            "8", "H"
    );

    @Override public String recode( String value, List<ModalityDto> modalities) {
        if(Objects.isNull(value)) return null;
        return numberToLetterMap.getOrDefault(value, null);
    }
}
