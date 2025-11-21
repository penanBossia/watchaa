package fr.mediametrie.panel.transverse.pivotpanel.validator.internal.validation;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.CSVFileDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ControlDto;
import fr.mediametrie.panel.transverse.pivotpanel.validator.internal.model.ValidationRule;
import lombok.RequiredArgsConstructor;
import org.jeasy.rules.api.Facts;
import org.jeasy.rules.api.Rules;
import org.jeasy.rules.api.RulesEngine;
import org.jeasy.rules.core.DefaultRulesEngine;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class ValidationRulesBuilder {

    public static final String SOURCE = "source";
    public static final String CSV_FILE = "csvFile";
    public static final String RDM_VARIABLES = "rdmVariables";
    public static final String CONTROLES = "controles";
    public static final String ID_PANELISTE = "IDPANELISTE";
    public static final String ID_CONTACT = "IDCONTACT";

    private final List<ValidationRule> validationRules;
    private final Facts facts = new Facts();
    private final Rules rules = new Rules();
    private final RulesEngine rulesEngine = new DefaultRulesEngine();

    public static ValidationRulesBuilder create(List<ValidationRule> validationRules) {
        return new ValidationRulesBuilder(validationRules);
    }

    public ValidationRulesBuilder withFacts(String source, CSVFileDto file, Set<String> rdmVariables, List<ControlDto> controlDtos) {
        facts.put(SOURCE, source);
        facts.put(CSV_FILE, file);
        facts.put(RDM_VARIABLES, rdmVariables);
        facts.put(CONTROLES, controlDtos);
        return this;
    }

    public ValidationRulesBuilder build() {
        validationRules.forEach(rules::register);
        return this;
    }

    public List<ControlDto> fire() {
        rulesEngine.fire(rules, facts);
        return facts.get(CONTROLES);
    }
}
