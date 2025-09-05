package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.configuration;

import fr.mediametrie.panel.transverse.pivotpanel.common.chain.ChainBuilder;
import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Chainable;
import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.SystemTranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class TranslationHandlerConfig {
    /**
     *
     * @param handlers the list of handlers
     * @return the chain of handlers for translation process.
     * The order of handlers is as following :
     * 1. ParseFileStep
     * 2. FetchDataDictionaryStep
     * 3. ControlVariablesStep
     * 4. BuildPivotsStep
     * 5. FillPivotChildrenStep
     * 6. ExtractEventsStep
     * 7. PublishEventsStep
     */
    @Bean
    public Chainable<SystemTranslationContext> systemTranslationChain(final List<Handler<SystemTranslationContext>> handlers) {
        return buildSystemTranslationChain(handlers);
    }

    /**
     *
     * @param handlers the list of handlers
     * @return the chain of handlers for System translation process.
     * The order of handlers is as following :
     * 1. ClonePivotsStep
     * 2. getVariablesFromRDMStep
     * 3. UpdateTargetPivotsStep
     * 4. PublishTargetPivotsStep
     */
    @Bean
    public Chainable<TranslationContext> translationChain(final List<Handler<TranslationContext>> handlers) {
        return buildTranslationChain(handlers);
    }

    private Chainable<TranslationContext> buildTranslationChain(final List<Handler<TranslationContext>> handlers) {
        final ChainBuilder<TranslationContext> builder = ChainBuilder.chainBuilder();
        final ChainBuilder<TranslationContext>.SuccessorBuilder successorBuilder = builder.first(handlers.getFirst());
        for (int i = 1; i < handlers.size(); i++) {
            successorBuilder.next(handlers.get(i));
        }
        return successorBuilder.build();
    }

    private Chainable<SystemTranslationContext> buildSystemTranslationChain(final List<Handler<SystemTranslationContext>> handlers) {
        final ChainBuilder<SystemTranslationContext> builder = ChainBuilder.chainBuilder();
        final ChainBuilder<SystemTranslationContext>.SuccessorBuilder successorBuilder = builder.first(handlers.getFirst());
        for (int i = 1; i < handlers.size(); i++) {
            successorBuilder.next(handlers.get(i));
        }
        return successorBuilder.build();
    }
}
