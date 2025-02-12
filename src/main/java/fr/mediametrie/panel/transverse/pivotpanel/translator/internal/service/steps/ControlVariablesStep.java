package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.Controle;
import fr.mediametrie.panel.transverse.pivotpanel.translator.external.ExternalInterface;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.handler.TranslationHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ControlVariablesStep extends TranslationHandler<TranslationContext> {
    private final ExternalInterface externalService;

    @Override
    public boolean process(TranslationContext context) {
        List<Controle> controles = externalService.validate(context.getCsvFile(), context.getVariableMap().keySet());
        context.setControles(controles);
        return handleNext(context);
    }
}