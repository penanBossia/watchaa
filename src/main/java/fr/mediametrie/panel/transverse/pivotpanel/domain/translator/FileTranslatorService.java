package fr.mediametrie.panel.transverse.pivotpanel.domain.translator;

import fr.mediametrie.panel.transverse.pivotpanel.domain.model.PivotObject;
import fr.mediametrie.panel.transverse.pivotpanel.domain.router.DataRouterUseCase;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class FileTranslatorService implements FileTranslatorUseCase {

    private final FileReaderUseCase fileReaderUseCase;
    private final DataRouterUseCase router;


    @Override
    public PivotObject processFile(String filePath) {

        PivotObject pivotObject = fileReaderUseCase.translateFile(filePath);
        // appeler rdm pour dictionnaire
        // appeler le controle
        this.router.routeData(pivotObject);
        // return
        return pivotObject;
    }
}
