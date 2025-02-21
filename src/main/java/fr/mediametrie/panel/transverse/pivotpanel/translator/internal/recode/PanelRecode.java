package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.recode;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ModalityDto;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public class PanelRecode implements Recode {

    private static Map<String, String> idPanlMap = Map.of(
            "1", "MMT",
            "2", "PAME",
            "3", "AIP"
    );

    @Override public String recode( String value, List<ModalityDto> modalities) {
        if(Objects.isNull(value)) return null;
        return idPanlMap.getOrDefault(value, null);
    }
}
