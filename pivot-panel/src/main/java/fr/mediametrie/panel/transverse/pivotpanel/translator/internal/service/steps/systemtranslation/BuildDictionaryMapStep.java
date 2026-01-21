package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.systemtranslation;

import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.DictionaryKey;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.port.RequesterInterface;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.SystemTranslationContext;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
@Order(0)
@RequiredArgsConstructor
public class BuildDictionaryMapStep implements Handler<SystemTranslationContext> {

    private final RequesterInterface requester;

    @Override public boolean process(SystemTranslationContext request) {
        String sourceSystem = request.getSourceSystem().name();
        String targetSystem = request.getTargetSystem().name();
        List<RDMVariableDto> rdmVariableDtoList = requester.getFilteredDataDictionaryForSystems(sourceSystem, targetSystem);
        // creation de la map (sourceLabel, sourceEntityType, sourceSystem) -> RDMVariableDto
        Map<DictionaryKey, RDMVariableDto> dictionnaryMap = rdmVariableDtoList.stream()
                .collect(Collectors.toMap(
                        dto -> new DictionaryKey(dto.getSourceLabel(), dto.getSourceEntityType(), sourceSystem),
                        Function.identity(),
                        (existing, replacement) -> existing));
        request.setDictionnaryMap(dictionnaryMap);
        return false;
    }
}
