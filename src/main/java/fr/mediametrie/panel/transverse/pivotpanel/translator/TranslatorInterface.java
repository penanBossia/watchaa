package fr.mediametrie.panel.transverse.pivotpanel.translator;

import fr.mediametrie.panel.transverse.pivotpanel.translator.externel.dto.PivotDto;

public interface TranslatorInterface {

    PivotDto translate(String filePath);
}
