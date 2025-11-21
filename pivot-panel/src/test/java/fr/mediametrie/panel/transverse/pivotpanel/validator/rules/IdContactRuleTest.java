package fr.mediametrie.panel.transverse.pivotpanel.validator.rules;

import fr.mediametrie.panel.transverse.pivotpanel.TestUtils;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ControlDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ControlLevel;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ControlType;
import fr.mediametrie.panel.transverse.pivotpanel.validator.internal.validation.rules.IdContactRule;
import org.jeasy.rules.api.Facts;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

import static fr.mediametrie.panel.transverse.pivotpanel.validator.internal.validation.ValidationRulesBuilder.*;
import static org.assertj.core.api.Assertions.assertThat;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@ExtendWith(MockitoExtension.class)
public class IdContactRuleTest {

    private final IdContactRule idContactRule = new IdContactRule();

    @ParameterizedTest
    @MethodSource("provideFacts")
    void testWhen(Facts facts, boolean expected) {
        boolean result = idContactRule.when(facts);
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void testThen() {
        Facts facts = TestUtils.createFacts("CAWI", new String[]{"idFoyer", "PDR"}, Set.of("idFoyer", "PDR"));
        idContactRule.then(facts);
        List<ControlDto> controlDtoList = facts.get(CONTROLES);
        assertThat(controlDtoList).hasSize(1);
        ControlDto controlDto = controlDtoList.getFirst();
        assertThat(controlDto.getType()).isEqualTo(ControlType.FILE);
        assertThat(controlDto.getLevel()).isEqualTo(ControlLevel.ERROR);
        assertThat(controlDto.getVariable()).isEqualTo("IDCONTACT");
        assertThat(controlDto.getMessage()).isEqualTo("La variable IDCONTACT n'existe pas dans le CSV");
    }


    private Stream<Arguments> provideFacts() {
        return Stream.of(
                Arguments.of(TestUtils.createFacts("CAWI", new String[]{"idFoyer", "PDR"}, Set.of("idFoyer", "PDR")), true),
                Arguments.of(TestUtils.createFacts("CAWI", new String[]{"IDCONTACT", "idFoyer", "PDR"}, Set.of("idFoyer", "PDR")), false)
        );
    }
}