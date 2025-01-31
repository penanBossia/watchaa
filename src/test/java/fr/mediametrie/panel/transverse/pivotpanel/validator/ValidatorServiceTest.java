package fr.mediametrie.panel.transverse.pivotpanel.validator;

import fr.mediametrie.panel.transverse.pivotpanel.validator.internal.ValidatorService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
public class ValidatorServiceTest {

    @InjectMocks
    private ValidatorService validatorService;


    @Test
    void testControl_AllVariablesExist() {
        List<String> variables = List.of("VAR1", "VAR2");
        Set<String> rdmVariables = Set.of("VAR1", "VAR2");

        List<String> warnings = validatorService.control(variables, rdmVariables);

        assertThat(warnings).isEmpty();
    }

    @Test
    void testControl_VariablesMissingInRDM() {
        List<String> variables = List.of("VAR1", "VAR2", "VAR3");
        Set<String> rdmVariables = Set.of("VAR1", "VAR2");

        List<String> warnings = validatorService.control(variables, rdmVariables);

        assertThat(warnings).containsExactly("La variable VAR3 présente dans le CSV, n'existe pas dans RDM");
    }

    @Test
    void testControl_VariablesMissingInCSV() {
        List<String> variables = List.of("VAR1", "VAR2");
        Set<String> rdmVariables = Set.of("VAR1", "VAR2", "VAR3");

        List<String> warnings = validatorService.control(variables, rdmVariables);

        assertThat(warnings).containsExactly("La variable VAR3 présente dans RDM, n'existe pas dans le CSV");
    }

    @Test
    void testControl_VariablesMissingInBoth() {
        List<String> variables = List.of("VAR1", "VAR3");
        Set<String> rdmVariables = Set.of("VAR1", "VAR2");

        List<String> warnings = validatorService.control(variables, rdmVariables);

        assertThat(warnings).containsExactly(
                "La variable VAR3 présente dans le CSV, n'existe pas dans RDM",
                "La variable VAR2 présente dans RDM, n'existe pas dans le CSV"
        );
    }
}
