package fr.mediametrie.panel.transverse.pivotpanel.validator.internal;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.CSVFileDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ControlDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.port.ValidatorInterface;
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
    public List<ControlDto> validate(String source, CSVFileDto file, Set<String> rdmVariables) {

        List<ControlDto> controlDtos = new ArrayList<>();

        controlDtos = ValidationRulesBuilder.create(validationRules)
                .withFacts(source, file, rdmVariables, controlDtos)
                .build()
                .fire();

        return controlDtos;
    }
}
