package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.handler.TranslationHandler;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.stereotype.Component;

import java.io.InputStreamReader;
import java.util.List;

@Component
public class ParseFileStep extends TranslationHandler<TranslationContext> {

    @Override
    public boolean process(TranslationContext context) {
        try (CSVReader reader = new CSVReader(new InputStreamReader(context.getFile().getInputStream()))) {
            List<String[]> rows = reader.readAll();

            if (CollectionUtils.isEmpty(rows) || rows.size() < 2) {
                throw new IllegalArgumentException("Empty file or invalid file content");
            }

            context.setRows(rows);
            return handleNext(context);
        } catch (CsvException e) {
            throw new RuntimeException("Error parsing CSV file", e);
        } catch (Exception e) {
            throw new IllegalArgumentException("Error occurred wile parsing file", e);
        }
    }
}