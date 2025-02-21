package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ControlDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.TypeControl;
import fr.mediametrie.panel.transverse.pivotpanel.common.port.ValidatorInterface;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashMap;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@ExtendWith(MockitoExtension.class)
class ControlVariablesStepTest {

    @Mock
    private ValidatorInterface validatorInterface;

    @InjectMocks
    private ControlVariablesStep step;

    @Test
    void itShouldControlFile() {
        // given
        final ControlDto controlDto = new ControlDto();
        controlDto.setVariable("MA_VARIABLE");
        controlDto.setType(TypeControl.ROW);
        controlDto.setMessage("Missing variable");
        final TranslationContext translationContext = new TranslationContext();
        translationContext.setVariableMap(new HashMap<>());
        Mockito.when(validatorInterface.validate(Mockito.any(), Mockito.any()))
                .thenReturn(List.of(controlDto));
        // when
        final boolean halt = step.process(translationContext);
        // then
        assertThat(halt).isFalse();
        assertThat(controlDto)
                .usingRecursiveComparison()
                .isEqualTo(translationContext.getControlDtoList().getFirst());
    }

}