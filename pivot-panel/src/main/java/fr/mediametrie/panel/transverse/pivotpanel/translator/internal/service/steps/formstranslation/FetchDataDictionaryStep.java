package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.formstranslation;

import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.DictionaryKey;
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
        String sourceSystem = context.getSource();
        Map<DictionaryKey, RDMVariableDto> variableMap = dataDictionaries.stream()
                .collect(Collectors.toMap(
                        dto -> new DictionaryKey(dto.getSourceLabel(), dto.getSourceEntityType(), sourceSystem),
                        Function.identity(),
                        (existing, replacement) -> existing));
        context.setRdmDictionnaryMap(variableMap);
        return false;
    }
}
