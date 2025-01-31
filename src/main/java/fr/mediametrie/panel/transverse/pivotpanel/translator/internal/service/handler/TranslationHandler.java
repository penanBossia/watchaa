package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.handler;

import lombok.Setter;

@Setter
public abstract class TranslationHandler<T> {

    protected TranslationHandler<T> next;

    protected boolean handleNext(T context) {
        if (next == null) {
            return true;
        }
        return next.process(context);
    }

    public abstract boolean process(T request);
}
