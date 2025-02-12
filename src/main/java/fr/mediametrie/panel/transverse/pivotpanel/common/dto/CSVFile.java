package fr.mediametrie.panel.transverse.pivotpanel.common.dto;

import java.util.List;

public record CSVFile(String[] headers, List<String[]> rows) {}
