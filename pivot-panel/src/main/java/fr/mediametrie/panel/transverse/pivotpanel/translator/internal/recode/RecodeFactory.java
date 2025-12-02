package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.recode;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RecodeType;
import lombok.experimental.UtilityClass;

import java.util.Map;

@UtilityClass
public class RecodeFactory {

    private static final Map<RecodeType, Recode> recodes = Map.of(
            RecodeType.DERNIERE_MODALITE_A_ZERO, new LastModalityToZeroRecode(),
            RecodeType.NUMERO_EN_LETTRE, new NumberToLetterRecode(),
            RecodeType.PANEL, new PanelRecode(),
            RecodeType.NO_RECODE, new NoRecode()
    );


    public static Recode getRecode(RecodeType recodeType) {
        return recodes.get(recodeType);
    }

}
