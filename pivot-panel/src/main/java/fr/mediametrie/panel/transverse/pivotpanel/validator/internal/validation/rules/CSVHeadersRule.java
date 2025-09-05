package fr.mediametrie.panel.transverse.pivotpanel.validator.internal.validation.rules;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.CSVFileDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ControlDto;
import fr.mediametrie.panel.transverse.pivotpanel.validator.internal.model.ValidationRule;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.jeasy.rules.annotation.Action;
import org.jeasy.rules.annotation.Condition;
import org.jeasy.rules.annotation.Rule;
import org.jeasy.rules.api.Facts;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.TypeControl.FILE;
import static fr.mediametrie.panel.transverse.pivotpanel.validator.internal.validation.ValidationRulesBuilder.*;

@Slf4j
@Rule(priority = 10, name = "CSV Column Validation", description = "Vérification des colonnes du CSV")
@Component
public class CSVHeadersRule extends ValidationRule {

    private final List<String> exclusions = List.of(IDPANELISTE, "NPF", "PDR", "IND_AIP");

    @Condition
    @Override
    public boolean when(Facts facts) {
        CSVFileDto file = facts.get(CSV_FILE);
        Set<String> rdmVariables = facts.get(RDM_VARIABLES);
        // Les colones IDPANELISTE, PDR, REP... ne doivent pas faire partie des variables à comparer
        Set<String> filteredHeaders = getFilteredCsvFileHeaders(file);
        return !rdmVariables.equals(filteredHeaders);
    }

    @Action
    @Override
    public void then(Facts facts) {
        List<ControlDto> controlDtos = facts.get(CONTROLES);
        CSVFileDto file = facts.get(CSV_FILE);
        Set<String> rdmVariables = facts.get(RDM_VARIABLES);
        Set<String> headers = getFilteredCsvFileHeaders(file);

        List<String> intersection = CollectionUtils.intersection(headers, rdmVariables).stream().toList();

        Collection<String> notExistsInCSV = CollectionUtils.disjunction(intersection, rdmVariables);
        Collection<String> notExistsInRDM = CollectionUtils.disjunction(intersection, headers);

        controlDtos.addAll(notExistsInRDM.stream()
                .map(var -> createControle(FILE,"La variable " + var + " présente dans le CSV, n'existe pas dans RDM", var))
                .toList());

        controlDtos.addAll(notExistsInCSV.stream()
                .map(var -> createControle(FILE,"La variable " + var + " présente dans RDM, n'existe pas dans le CSV", var))
                .toList());

        facts.put(CONTROLES, controlDtos);
    }

    private Set<String> getFilteredCsvFileHeaders(CSVFileDto file) {
        return Stream.of(file.headers())
                .map(String::toUpperCase)
                .filter(hd -> !exclusions.contains(hd))
                .map(this::extractRDMVariableLabel)
                .collect(Collectors.toSet());
    }

    private String extractRDMVariableLabel(String hd) {
        List<Pattern> patterns = List.of(Constants.REP_VARIABLE_PATTERN, Constants.PDR_VARIABLE_PATTERN, Constants.NUMBERED_VARIABLE_PATTERN);
        for (Pattern pattern : patterns) {
            Matcher matcher = pattern.matcher(hd);
            if (matcher.matches() && matcher.groupCount() >= 1) {
                return matcher.group(1);
            }
        }
        return hd;
    }
}

