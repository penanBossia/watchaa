package fr.mediametrie.panel.transverse.pivotpanel.domain.translator;

import fr.mediametrie.panel.transverse.pivotpanel.domain.model.PivotObject;

public interface FileReaderUseCase {
    PivotObject translateFile(String filePath);
}
