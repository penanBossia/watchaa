package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import fr.mediametrie.panel.transverse.pivotpanel.translator.external.ExternalInterface;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.handler.TranslationHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
public class ControlVariablesStep extends TranslationHandler<TranslationContext> {
    private final ExternalInterface externalService;

    @Override
    public boolean process(TranslationContext context) {
        List<String> warnings = externalService.control(Arrays.copyOfRange(context.getHeaders(), 1, context.getHeaders().length), context.getVariableMap().keySet());
        context.setWarnings(warnings);
        return handleNext(context);
    }
}