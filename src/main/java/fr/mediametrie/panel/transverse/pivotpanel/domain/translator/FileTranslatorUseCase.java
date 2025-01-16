package fr.mediametrie.panel.transverse.pivotpanel.domain.translator;

import fr.mediametrie.panel.transverse.pivotpanel.domain.model.PivotObject;

public interface FileTranslatorUseCase {

    PivotObject processFile(String filePath);
}
