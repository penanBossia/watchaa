package fr.mediametrie.panel.transverse.pivotpanel.common.dto;

import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvBindByPosition;
import lombok.Data;

@Data
public class ControlDto {
    @CsvBindByName(column = "CONTROL_TYPE")
    @CsvBindByPosition(position = 0)
    private ControlType type;

    @CsvBindByName(column = "CONTROL_LEVEL")
    @CsvBindByPosition(position = 1)
    private ControlLevel level;

    @CsvBindByName(column = "VARIABLE")
    @CsvBindByPosition(position = 2)
    private String variable;

    @CsvBindByName(column = "MESSAGE")
    @CsvBindByPosition(position = 3)
    private String message;
}
