package fr.mediametrie.panel.transverse.pivotpanel.validator.internal.model;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.Controle;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.TypeControle;
import lombok.extern.slf4j.Slf4j;
import org.jeasy.rules.api.Facts;

@Slf4j
public abstract class ValidationRule {


    public abstract boolean when(Facts facts);
    public abstract void then(Facts facts);

    protected Controle createControle(TypeControle type, String message, String variable) {
        log.warn(message);
        Controle controle = new Controle();
        controle.setType(type);
        controle.setMessage(message);
        controle.setVariable(variable);
        return controle;
    }
}
