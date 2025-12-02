package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service;

import com.opencsv.bean.StatefulBeanToCsv;
import com.opencsv.bean.StatefulBeanToCsvBuilder;
import com.opencsv.exceptions.CsvDataTypeMismatchException;
import com.opencsv.exceptions.CsvException;
import com.opencsv.exceptions.CsvRequiredFieldEmptyException;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ControlDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.configuration.CustomColumnPositionStrategy;
import org.springframework.stereotype.Service;

import java.io.PrintWriter;
import java.util.List;

import static com.opencsv.ICSVWriter.NO_QUOTE_CHARACTER;
import static fr.mediametrie.panel.transverse.pivotpanel.common.ModuleConstants.SEMI_COLON;

@Service
public class ControleCsvWritter {

    /**
     * Génère un fichier CSV à partir d'une liste de contrôles et l'écrit dans la réponse HTTP
     * @param writer Writer
     * @param controlDtoList Liste de contrôles
     */
    public void writeControlesCsv(PrintWriter writer, List<ControlDto> controlDtoList) throws CsvException {
        try {

            var mappingStrategy = new CustomColumnPositionStrategy<ControlDto>();
            mappingStrategy.setType(ControlDto.class);

            StatefulBeanToCsv<ControlDto> beanToCsv = new StatefulBeanToCsvBuilder<ControlDto>(writer)
                    .withMappingStrategy(mappingStrategy)
                    .withQuotechar(NO_QUOTE_CHARACTER)
                    .withSeparator(SEMI_COLON)
                    .build();

            beanToCsv.write(controlDtoList);
        } catch (CsvDataTypeMismatchException | CsvRequiredFieldEmptyException e) {
            throw new CsvException("Erreur lors de l'écriture du fichier CSV");
        }
    }
}
