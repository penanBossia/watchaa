package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service;

import fr.mediametrie.panel.transverse.pivotpanel.translator.TranslatorInterface;
import fr.mediametrie.panel.transverse.pivotpanel.translator.external.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.external.dto.ResponseDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.handler.TranslationHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static fr.mediametrie.panel.transverse.pivotpanel.translator.internal.configuration.ModuleConstants.GPAN;
import static fr.mediametrie.panel.transverse.pivotpanel.translator.internal.configuration.ModuleConstants.SALESFORCE;

@Service
@RequiredArgsConstructor
public class TranslationService implements TranslatorInterface {

    /**
     * First step of the translation process
     */
    private final TranslationHandler<TranslationContext> translationHandler;

    @Override
    @Transactional
    public ResponseDto translate(MultipartFile file, String source) {

        TranslationContext context = initContext(file, source);

        if(translationHandler.process(context)) {
            return ResponseDto.builder().result(context.getResult()).controles(context.getControles()).build();
        }

        return ResponseDto.builder().controles(context.getControles()).build();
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
        Map<String, List<PivotDto>> result = new HashMap<>();
        result.put(GPAN, new ArrayList<>());
        result.put(SALESFORCE, new ArrayList<>());
        context.setResult(result);
        context.setControles(new ArrayList<>());
        return context;
    }
}