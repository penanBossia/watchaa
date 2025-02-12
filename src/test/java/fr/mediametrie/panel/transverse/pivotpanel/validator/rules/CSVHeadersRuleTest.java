package fr.mediametrie.panel.transverse.pivotpanel.validator.rules;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.CSVFile;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.Controle;
import fr.mediametrie.panel.transverse.pivotpanel.validator.internal.validation.rules.CSVHeadersRule;
import org.jeasy.rules.api.Facts;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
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
public class CSVHeadersRuleTest {

    private final CSVHeadersRule csvHeadersRule = new CSVHeadersRule();

    @ParameterizedTest
    @MethodSource("provideFactsForWhen")
    void testWhen(Facts facts, boolean expected) {
        boolean result = csvHeadersRule.when(facts);
        assertThat(result).isEqualTo(expected);
    }

    @ParameterizedTest
    @MethodSource("provideFactsForThen")
    void testThen(Facts facts) {
        csvHeadersRule.then(facts);
        List<Controle> controles = facts.get(CONTROLES);
        assertThat(controles).isNotNull();
    }

    private Stream<Arguments> provideFactsForThen() {
        return Stream.of(
                Arguments.of(createFacts(new String[]{"idPaneliste", "idFoyer", "PDR"}, Set.of("idFoyer", "PDR", "XLR")))
        );
    }

    private Stream<Arguments> provideFactsForWhen() {
        return Stream.of(
                Arguments.of(createFacts(new String[]{"idPaneliste", "idFoyer", "PDR"}, Set.of("idFoyer", "PDR")), false),
                Arguments.of(createFacts(new String[]{"idPaneliste", "idFoyer", "PDR"}, Set.of("idFoyer", "PDR", "XLR")), true)
        );
    }

    private static Facts createFacts(String[] headers, Set<String> rdmVariables) {
        Facts facts = new Facts();
        List<String[]> rows = new ArrayList<>();
        rows.add(new String[]{"1", "1"});
        facts.put(CONTROLES, new ArrayList<Controle>());
        facts.put(CSV_FILE, new CSVFile(headers, rows));
        facts.put(RDM_VARIABLES, rdmVariables);
        return facts;
    }
}