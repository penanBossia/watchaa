package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service;

import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Chainable;
import fr.mediametrie.panel.transverse.pivotpanel.common.port.TranslatorInterface;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ResponseDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class TranslationService implements TranslatorInterface {

    /**
     * First step of the translation process
     */
    private final Chainable<TranslationContext> translationChain;

    @Override
    @Transactional
    public ResponseDto translate(MultipartFile file, String source) {

        TranslationContext context = initContext(file, source);
        translationChain.process(context);

        return ResponseDto.builder()
                .pivotDtoList(context.getPivotDtoList())
                .pivotGPANEvent(context.getPivotGPANEvent())
                .pivotSFEvent(context.getPivotSFEvent())
                .controlDtoList(context.getControlDtoList())
                .build();
    }

    /**
     * Initialize the context
     * @param file CSV file from Voxco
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
}