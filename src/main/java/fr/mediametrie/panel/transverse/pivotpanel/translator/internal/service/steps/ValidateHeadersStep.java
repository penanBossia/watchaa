package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.handler.TranslationHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import static fr.mediametrie.panel.transverse.pivotpanel.translator.internal.configuration.ModuleConstants.ID_PANELISTE;

@Component
@RequiredArgsConstructor
public class ValidateHeadersStep extends TranslationHandler<TranslationContext> {
    @Override
    public boolean process(TranslationContext context) {
        String[] headers = context.getRows().getFirst();
        if (!ID_PANELISTE.equals(headers[0])) {
            throw new IllegalArgumentException("Invalid file, the first column must be IDPANELISTE");
        }
        context.setHeaders(headers);

        return handleNext(context);
    }
}