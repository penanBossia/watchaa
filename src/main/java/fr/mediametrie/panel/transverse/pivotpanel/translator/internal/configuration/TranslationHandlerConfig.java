package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.configuration;

import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.handler.TranslationHandler;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TranslationHandlerConfig {

    /**
     * Create the TranslationStepService bean
     * @param parseFileStep Parsing step
     * @param fetchDataDictionaryStep Fetching data dictionary step
     * @param validateHeadersStep Validating headers step
     * @param controlVariablesStep Controlling variables step
     * @param buildPivotsStep Building pivots step
     * @param publishEventsStep Publishing events step
     * @return TranslationStepService bean
     */
    @Bean
    public TranslationHandler<TranslationContext> translationHandler(ParseFileStep parseFileStep, FetchDataDictionaryStep fetchDataDictionaryStep,
                                                                         ValidateHeadersStep validateHeadersStep, ControlVariablesStep controlVariablesStep,
                                                                         BuildPivotsStep buildPivotsStep, PublishEventsStep publishEventsStep) {
        parseFileStep.setNext(fetchDataDictionaryStep);
        fetchDataDictionaryStep.setNext(validateHeadersStep);
        validateHeadersStep.setNext(controlVariablesStep);
        controlVariablesStep.setNext(buildPivotsStep);
        buildPivotsStep.setNext(publishEventsStep);

        return parseFileStep;
    }
}
