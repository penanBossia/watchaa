package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service;

import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Chainable;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ResponseDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.TypeSystem;
import fr.mediametrie.panel.transverse.pivotpanel.common.port.TranslatorInterface;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.SystemTranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TranslationService implements TranslatorInterface {
    /**
     * First step of the translation process
     */
    private final Chainable<TranslationContext> translationChain;
    private final Chainable<SystemTranslationContext> systemTranslationChain;

    @Override
    @Transactional
    public ResponseDto formTranslate(MultipartFile file, String source) {

        TranslationContext context = initContext(file, source);
        translationChain.process(context);

        return ResponseDto.builder()
                .pivotDtoList(context.getPivotDtoList())
                .pivotGFREvent(context.getPivotGFREvent())
                .pivotANIMATIONEvent(context.getPivotANIMATIONEvent())
                .controlDtoList(context.getControlDtoList())
                .build();
    }

    @Override
    public List<PivotDto> systemTranslate(List<PivotDto> sourcePivots, TypeSystem sourceSystem, TypeSystem targetSystem) {
        SystemTranslationContext request = initSystemTranslationContext(sourcePivots, sourceSystem, targetSystem);
        systemTranslationChain.process(request);
        return request.getTargetPivots();
    }

    /**
     * Initialize the context
     *
     * @param file   CSV file from Voxco
     * @param source Source of the file (CATI, CAWI, ...)
     * @return TranslationContext
     */
    private TranslationContext initContext(MultipartFile file, String source) {
        TranslationContext context = new TranslationContext();
        context.setFile(file);
        context.setSource(source);
        context.setControlDtoList(new ArrayList<>());
        context.setPivotDtoList(new ArrayList<>());
        return context;
    }

    /**
     * Initialize the system translation context
     *
     * @param sourcePivots pivots list from the source system
     * @param source       system source type (ANIMATION, GFR, ...)
     * @param target       system target type (ANIMATION, GFR, ...)
     * @return TranslationContext
     */
    private SystemTranslationContext initSystemTranslationContext(List<PivotDto> sourcePivots,
                                                                  TypeSystem source, TypeSystem target) {
        SystemTranslationContext context = new SystemTranslationContext();
        context.setSourcePivots(sourcePivots);
        context.setSourceSystem(source);
        context.setTargetSystem(target);
        return context;
    }
}