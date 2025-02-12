package fr.mediametrie.panel.transverse.pivotpanel.validator.rules;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.CSVFile;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.Controle;
import fr.mediametrie.panel.transverse.pivotpanel.validator.internal.validation.rules.IDPanelisteRule;
import org.jeasy.rules.api.Facts;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

import static fr.mediametrie.panel.transverse.pivotpanel.validator.internal.validation.ValidationRulesBuilder.*;
import static org.assertj.core.api.Assertions.assertThat;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@ExtendWith(MockitoExtension.class)
public class IDPanelisteRuleTest {

    private final IDPanelisteRule idPanelisteRule = new IDPanelisteRule();

    @ParameterizedTest
    @MethodSource("provideFactsForWhen")
    void testWhen(Facts facts, boolean expected) {
        boolean result = idPanelisteRule.when(facts);
        assertThat(result).isEqualTo(expected);
    }

    @ParameterizedTest
    @MethodSource("provideFactsForThen")
    void testThen(Facts facts) {
        idPanelisteRule.then(facts);
        List<Controle> controles = facts.get(CONTROLES);
        assertThat(controles).isNotNull();
    }

    private Stream<Arguments> provideFactsForThen() {
        return Stream.of(
                Arguments.of(createFacts(new String[]{"idFoyer", "PDR"}, Set.of("idFoyer", "PDR")))
        );
    }

    private Stream<Arguments> provideFactsForWhen() {
        return Stream.of(
                Arguments.of(createFacts(new String[]{"idFoyer", "PDR"}, Set.of("idFoyer", "PDR")), true),
                Arguments.of(createFacts(new String[]{"IDPANELISTE", "idFoyer", "PDR"}, Set.of("idFoyer", "PDR")), false)
        );
    }

    private static Facts createFacts(String[] headers, Set<String> rdmVariables) {
        Facts facts = new Facts();
        List<String[]> rows = new ArrayList<>();
        rows.add(new String[]{"1", "1"});
        facts.put(CSV_FILE, new CSVFile(headers, rows));
        facts.put(RDM_VARIABLES, rdmVariables);
        facts.put(CONTROLES, new ArrayList<Controle>());
        return facts;
    }
}