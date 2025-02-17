package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.configuration;

import fr.mediametrie.panel.transverse.pivotpanel.common.chain.ChainBuilder;
import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Chainable;
import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class TranslationHandlerConfig {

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
}
