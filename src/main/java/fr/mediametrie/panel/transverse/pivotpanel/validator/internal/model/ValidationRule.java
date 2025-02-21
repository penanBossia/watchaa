package fr.mediametrie.panel.transverse.pivotpanel.validator.internal.model;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ControlDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.TypeControl;
import lombok.extern.slf4j.Slf4j;
import org.jeasy.rules.api.Facts;

@Slf4j
public abstract class ValidationRule {


    public abstract boolean when(Facts facts);
    public abstract void then(Facts facts);

    protected ControlDto createControle(TypeControl type, String message, String variable) {
        log.warn(message);
        ControlDto controlDto = new ControlDto();
        controlDto.setType(type);
        controlDto.setMessage(message);
        controlDto.setVariable(variable);
        return controlDto;
    }
}
