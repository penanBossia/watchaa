package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.formstranslation;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ControlDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ControlLevel;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ControlType;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.DictionaryKey;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.port.ValidatorInterface;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mockito;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class ControlVariablesStepTest {

    private final ValidatorInterface validator = Mockito.mock(ValidatorInterface.class);

    final ControlVariablesStep step = new ControlVariablesStep(validator);

    @ParameterizedTest
    @MethodSource("createTestParams")
    void itShouldControlFile(ControlLevel level, boolean expectedHalt) {
        // given
        final ControlDto controlDto = new ControlDto();
        controlDto.setLevel(level);
        controlDto.setVariable("MA_VARIABLE");
        controlDto.setType(ControlType.ROW);
        controlDto.setMessage("Missing variable");
        final TranslationContext translationContext = new TranslationContext();
        Map<DictionaryKey, RDMVariableDto> emptyMap = new HashMap<>();
        translationContext.setRdmDictionnaryMap(emptyMap);
        Mockito.when(validator.validate(Mockito.any(), Mockito.any(), Mockito.any()))
                .thenReturn(List.of(controlDto));
        // when
        final boolean halt = step.process(translationContext);

        // then
        assertThat(expectedHalt).isEqualTo(halt);
        assertThat(controlDto)
                .usingRecursiveComparison()
                .isEqualTo(translationContext.getControlDtoList().getFirst());
    }

    private Stream<Arguments> createTestParams() {
        return Stream.of(
                Arguments.of(ControlLevel.ERROR, true),
                Arguments.of(ControlLevel.WARNING, false)
        );
    }

}