package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.formstranslation;

import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.port.RequesterInterface;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Order(10)
@Component
@RequiredArgsConstructor
public class FetchDataDictionaryStep implements Handler<TranslationContext> {

    private final RequesterInterface requesterInterface;

    @Override
    public boolean process(TranslationContext context) {
        List<RDMVariableDto> dataDictionaries = requesterInterface.getDataDictionaryBySource(context.getSource(), context.getVague());
        Map<String, RDMVariableDto> variableMap = dataDictionaries.stream()
                .collect(Collectors.toMap(RDMVariableDto::getSourceLabel, Function.identity()));
        context.setRdmDictionnaryMap(variableMap);
        return false;
    }
}
