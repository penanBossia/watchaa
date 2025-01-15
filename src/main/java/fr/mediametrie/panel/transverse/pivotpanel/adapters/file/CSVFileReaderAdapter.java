package fr.mediametrie.panel.transverse.pivotpanel.adapters.file;

import fr.mediametrie.panel.transverse.pivotpanel.domain.translator.FileReaderInputPort;
import fr.mediametrie.panel.transverse.pivotpanel.domain.translator.Modalite;
import fr.mediametrie.panel.transverse.pivotpanel.domain.translator.PivotObject;
import fr.mediametrie.panel.transverse.pivotpanel.domain.translator.Source;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Collections;

@Component
public class CSVFileReaderAdapter implements FileReaderInputPort {

    @Override
    public PivotObject translateFile(String filePath) {
        Source source = Source.builder()
                .libelleSource("CATI")
                .obligatoire("false")
                .build();

        Modalite modalite1 = Modalite.builder()
                .id(1)
                .libelle("OUI")
                .numeroModaliteSource(1)
                .numeroModaliteDestination(2)
                .build();

        Modalite modalite2 = Modalite.builder()
                .id(2)
                .libelle("NON")
                .numeroModaliteSource(2)
                .numeroModaliteDestination(1)
                .build();

        return  PivotObject.builder()
                .id(2)
                .libelleCourt("PDR")
                .libelleLong("PDR")
                .debut("2006-01-02")
                .fin("9999-12-31")
                .libelleVoxco("PDR")
                .typeEntite("FOYER")
                .sources(Collections.singletonList(source))
                .destination("GPAN")
                .modalites(Arrays.asList(modalite1, modalite2))
                .build();
    }
}
