package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.systemtranslation;

import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.mapper.PivotDtoMapper;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.SystemTranslationContext;
import lombok.RequiredArgsConstructor;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Order(0)
@RequiredArgsConstructor
public class ClonePivotsStep implements Handler<SystemTranslationContext> {

    private final PivotDtoMapper mapper;

    @Override public boolean process(SystemTranslationContext request) {

        if (CollectionUtils.isEmpty(request.getSourcePivots())) {
            return true;
        }

        List<PivotDto> clonedPivots = request.getSourcePivots().stream().map(mapper::clonePivotDto).toList();
        request.setTargetPivots(clonedPivots);

        return false;
    }
}
