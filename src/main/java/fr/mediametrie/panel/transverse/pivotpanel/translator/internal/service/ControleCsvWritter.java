package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service;

import com.opencsv.bean.StatefulBeanToCsv;
import com.opencsv.bean.StatefulBeanToCsvBuilder;
import com.opencsv.exceptions.CsvDataTypeMismatchException;
import com.opencsv.exceptions.CsvRequiredFieldEmptyException;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.Controle;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.configuration.CustomColumnPositionStrategy;
import org.springframework.stereotype.Service;

import java.io.PrintWriter;
import java.util.List;

import static com.opencsv.ICSVWriter.DEFAULT_SEPARATOR;
import static com.opencsv.ICSVWriter.NO_QUOTE_CHARACTER;

@Service
public class ControleCsvWritter {

    /**
     * Génère un fichier CSV à partir d'une liste de contrôles et l'écrit dans la réponse HTTP
     * @param writer Writer
     * @param controles Liste de contrôles
     */
    public void writeControlesCsv(PrintWriter writer, List<Controle> controles) {
        try {

            var mappingStrategy = new CustomColumnPositionStrategy<Controle>();
            mappingStrategy.setType(Controle.class);

            StatefulBeanToCsv<Controle> beanToCsv = new StatefulBeanToCsvBuilder<Controle>(writer)
                    .withMappingStrategy(mappingStrategy)
                    .withQuotechar(NO_QUOTE_CHARACTER)
                    .withSeparator(DEFAULT_SEPARATOR)
                    .build();

            beanToCsv.write(controles);
        } catch (CsvDataTypeMismatchException | CsvRequiredFieldEmptyException e) {
            throw new RuntimeException("Erreur lors de l'écriture du fichier CSV", e);
        }
    }
}
