package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.formstranslation;

import com.opencsv.CSVParser;
import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.opencsv.exceptions.CsvException;
import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.CSVFileDto;
import fr.mediametrie.panel.transverse.pivotpanel.exception.CsvReadingException;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

import static fr.mediametrie.panel.transverse.pivotpanel.common.ModuleConstants.SEMI_COLON;

@Order(0)
@Component
public class ParseFileStep implements Handler<TranslationContext> {

    final Pattern FILE_NAME_PATTERN = Pattern.compile("^[^_]+_[^_]+_[^_]+_[^_]+$");

    @Override
    public boolean process(TranslationContext context) {

        if (!Objects.equals(context.getFile().getContentType(), "text/csv")) {
            throw new IllegalArgumentException("Le fichier doit être de type CSV");
        }

        if (Objects.isNull(context.getFile().getOriginalFilename())) {
            throw new IllegalArgumentException("Le nom du fichier est requis");
        }

        if (!FILE_NAME_PATTERN.matcher(context.getFile().getOriginalFilename()).matches()) {
            throw new IllegalArgumentException("Le nom du fichier est mal formatté");
        }

        final CSVParser parser = new CSVParserBuilder().withSeparator(SEMI_COLON).build();

        try (CSVReader reader = new CSVReaderBuilder(new InputStreamReader(context.getFile().getInputStream()))
                .withCSVParser(parser)
                .build()) {

            List<String[]> rows = reader.readAll();

            if (CollectionUtils.isEmpty(rows) || rows.size() < 2) {
                throw new IllegalArgumentException("Le fichier est vide ou ne contient pas de données");
            }

            // Suppresion des espaces superflus dans les en-têtes
            String[] headers = rows.getFirst();
            for (int i = 0; i < headers.length; i++) {
                headers[i] = headers[i].replace("\uFEFF", "").trim();
            }

            String originalFilename = Objects.requireNonNull(
                    context.getFile().getOriginalFilename(),
                    "Le nom du fichier ne peut pas être vide"
            );

            context.setVague(originalFilename.split("_")[2]);
            context.setCsvFileDto(new CSVFileDto(headers, rows.subList(1, rows.size())));

            return false;

        } catch (CsvException | IOException e) {
            throw new CsvReadingException("Erreur de lecture du fichier CSV", e);
        }
    }
}