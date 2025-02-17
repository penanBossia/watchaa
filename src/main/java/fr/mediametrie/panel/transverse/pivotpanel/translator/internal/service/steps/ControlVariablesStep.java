package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ControlDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.common.port.ValidatorInterface;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Order(20)
@Component
@RequiredArgsConstructor
public class ControlVariablesStep implements Handler<TranslationContext> {

    private final ValidatorInterface validatorInterface;

    @Override
    public boolean process(TranslationContext context) {
        List<ControlDto> controlDtoList = validatorInterface.validate(context.getCsvFileDto(), context.getVariableMap().keySet());
        context.setControlDtoList(controlDtoList);
        return false;
    }
}