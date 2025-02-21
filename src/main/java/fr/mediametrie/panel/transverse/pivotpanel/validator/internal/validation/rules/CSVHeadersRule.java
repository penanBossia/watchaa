package fr.mediametrie.panel.transverse.pivotpanel.validator.internal.validation.rules;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.CSVFileDto;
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
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.TypeControl.FILE;
import static fr.mediametrie.panel.transverse.pivotpanel.validator.internal.validation.ValidationRulesBuilder.*;

@Slf4j
@Rule(name = "CSV Column Validation", description = "Vérification des colonnes du CSV")
@Component
public class CSVHeadersRule extends ValidationRule {

    @Condition
    @Override
    public boolean when(Facts facts) {
        CSVFileDto file = facts.get(CSV_FILE);
        Set<String> rdmVariables = facts.get(RDM_VARIABLES);
        // L'IDPaneliste ne doit pas faire partie des variables à comparer
        Set<String> headers = Stream.of(file.headers()).filter(hd -> !IDPANELISTE.equalsIgnoreCase(hd)).collect(Collectors.toSet());
        return !rdmVariables.equals(headers);
    }

    @Action
    @Override
    public void then(Facts facts) {
        List<ControlDto> controlDtos = facts.get(CONTROLES);
        CSVFileDto file = facts.get(CSV_FILE);
        Set<String> rdmVariables = facts.get(RDM_VARIABLES);
        Set<String> headers = Stream.of(file.headers()).filter(hd -> !IDPANELISTE.equals(hd)).collect(Collectors.toSet());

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
}

