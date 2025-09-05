package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ControlDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.common.port.ValidatorInterface;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Order(20)
@Component
@RequiredArgsConstructor
public class ControlVariablesStep implements Handler<TranslationContext> {

    private final ValidatorInterface validatorInterface;

    @Override
    public boolean process(TranslationContext context) {
        Set<String> rdmVariablesLabels = context.getVariableMap().keySet().stream()
                .map(String::toUpperCase)
                .collect(Collectors.toSet());
        List<ControlDto> controlDtoList = validatorInterface.validate(context.getCsvFileDto(), rdmVariablesLabels);
        context.setControlDtoList(controlDtoList);
        return false;
    }
}