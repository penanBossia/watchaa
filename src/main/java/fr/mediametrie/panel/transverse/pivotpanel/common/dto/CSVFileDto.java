package fr.mediametrie.panel.transverse.pivotpanel.common.dto;

import java.util.List;

public record CSVFileDto(String[] headers, List<String[]> rows) {}
