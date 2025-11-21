package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.formstranslation;

import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import org.apache.logging.log4j.util.Strings;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Component
@Order(30)
public class BuildDataMapStep implements Handler<TranslationContext> {
    /**
     *
     * construit la map des données où :
     *  la clé est l'identifiant du foyer et la valeur est une map de données dont :
     *  la clé est le nom de la variable (entête du CSV) et la valeur est la valeur de la variable (row du CSV).
     *  Les valeurs nulles ou vides sont filtrées de cette map de données
     */
    @Override
    public boolean process(TranslationContext request) {

        String[] headers = request.getCsvFileDto().headers();
        List<String[]> rows = request.getCsvFileDto().rows();

        Map<String, Map<String, String>> rowToMap = new HashMap<>();
        rows.stream()
                .filter(row -> Strings.isNotBlank(row[0]))
                .forEach(row -> {
                    final String rowId = row[0]; // contains idFoyer for CATI or idIndividual for CAWI
                    Map<String, String> variablesMap = new HashMap<>();
                    for (int i = 0; i < headers.length; i++) {
                        if (Objects.nonNull(row[i]) && Strings.isNotBlank(row[i])) {
                            variablesMap.put(headers[i], row[i]);
                        }
                    }
                    rowToMap.put(rowId, variablesMap);
                });
        request.setDataMap(rowToMap);
        return false;
    }
}
