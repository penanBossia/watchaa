package fr.mediametrie.panel.transverse.pivotpanel.domain.translator;

import fr.mediametrie.panel.transverse.pivotpanel.domain.router.DataRouterInputPort;
import fr.mediametrie.panel.transverse.pivotpanel.domain.router.RouterOutputPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class FileTranslatorService implements FileTranslatorInputPort  {

    private final FileReaderInputPort fileReader;
    private final DataRouterInputPort router;


    @Override
    public PivotObject processFile(String filePath) {

        PivotObject pivotObject = fileReader.translateFile(filePath);

        this.router.routeData(pivotObject);

        return pivotObject;
    }
}
