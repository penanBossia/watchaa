package fr.mediametrie.panel.transverse.pivotpanel.domain.translator;

public interface FileReaderInputPort {
    PivotObject translateFile(String filePath);
}
