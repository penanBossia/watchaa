package fr.mediametrie.panel.transverse.pivotpanel.validator.internal.model;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ControlDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ControlLevel;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ControlType;
import lombok.extern.slf4j.Slf4j;
import org.jeasy.rules.api.Facts;

@Slf4j
public abstract class ValidationRule {


    public abstract boolean when(Facts facts);
    public abstract void then(Facts facts);

    protected ControlDto createControl(ControlType type, ControlLevel level, String message, String variable) {
        log.warn(message);
        ControlDto controlDto = new ControlDto();
        controlDto.setType(type);
        controlDto.setLevel(level);
        controlDto.setMessage(message);
        controlDto.setVariable(variable);
        return controlDto;
    }
}
