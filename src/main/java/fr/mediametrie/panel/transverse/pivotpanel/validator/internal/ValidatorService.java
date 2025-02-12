package fr.mediametrie.panel.transverse.pivotpanel.validator.internal;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.CSVFile;
import fr.mediametrie.panel.transverse.pivotpanel.validator.ValidatorInterface;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.Controle;
import fr.mediametrie.panel.transverse.pivotpanel.validator.internal.model.ValidationRule;
import fr.mediametrie.panel.transverse.pivotpanel.validator.internal.validation.ValidationRulesBuilder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
public class ValidatorService implements ValidatorInterface {

    private final List<ValidationRule> validationRules;

    @Override
    public List<Controle> validate(CSVFile file, Set<String> rdmVariables) {

        List<Controle> controles = new ArrayList<>();

        controles = ValidationRulesBuilder.create(validationRules)
                .withFacts(file, rdmVariables, controles)
                .build()
                .fire();

        return controles;
    }
}
