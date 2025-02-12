package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.CSVFile;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.handler.TranslationHandler;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Objects;

@Component
public class ParseFileStep extends TranslationHandler<TranslationContext> {

    @Override
    public boolean process(TranslationContext context) {

        if (!Objects.equals(context.getFile().getContentType(), "text/csv")) {
            throw new IllegalArgumentException("Le fichier doit être de type CSV");
        }

        try (CSVReader reader = new CSVReader(new InputStreamReader(context.getFile().getInputStream()))) {
            List<String[]> rows = reader.readAll();

            if (CollectionUtils.isEmpty(rows) || rows.size() < 2) {
                throw new IllegalArgumentException("Le fichier est vide ou ne contient pas de données");
            }

            context.setCsvFile(new CSVFile(rows.getFirst(), rows.subList(1, rows.size())));

            return handleNext(context);
        } catch (CsvException | IOException e) {
            throw new RuntimeException("Erreur de lecture du fichier CSV", e);
        }
    }
}