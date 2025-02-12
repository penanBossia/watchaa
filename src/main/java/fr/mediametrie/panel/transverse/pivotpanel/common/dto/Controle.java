package fr.mediametrie.panel.transverse.pivotpanel.common.dto;

import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvBindByPosition;
import lombok.Data;


@Data
public class Controle {

    @CsvBindByName(column = "CONTROLE_TYPE")
    @CsvBindByPosition(position = 0)
    private TypeControle type;

    @CsvBindByName(column = "VARIABLE")
    @CsvBindByPosition(position = 1)
    private String variable;

    @CsvBindByName(column = "MESSAGE")
    @CsvBindByPosition(position = 2)
    private String message;
}
