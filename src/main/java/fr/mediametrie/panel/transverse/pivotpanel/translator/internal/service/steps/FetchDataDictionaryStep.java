package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import fr.mediametrie.panel.transverse.pivotpanel.requester.external.dto.RDMVariable;
import fr.mediametrie.panel.transverse.pivotpanel.translator.external.ExternalInterface;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.handler.TranslationHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class FetchDataDictionaryStep extends TranslationHandler<TranslationContext> {
    private final ExternalInterface externalService;

    @Override
    public boolean process(TranslationContext context) {
        List<RDMVariable> dataDictionaries = externalService.getDataDictionaryBySource(context.getSource());
        Map<String, RDMVariable> variableMap = dataDictionaries.stream()
                .collect(Collectors.toMap(rdm -> rdm.getSource().getLibelleVoxco(), Function.identity()));
        context.setVariableMap(variableMap);
        return handleNext(context);
    }
}