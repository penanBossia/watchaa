package fr.mediametrie.panel.transverse.pivotpanel.validator;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.CSVFileDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ControlDto;
import fr.mediametrie.panel.transverse.pivotpanel.validator.internal.ValidatorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.modulith.test.ApplicationModuleTest;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

@ApplicationModuleTest
public class ValidatorServiceTest {

    @Autowired
    private ValidatorService validatorService;


    @Test
    void testValidate_Missing_IDPANELISTE() {
        Set<String> rdmVariables = Set.of("VAR1", "VAR2");
        List<String[]> rows = new ArrayList<>();
        rows.add(new String[]{"1", "2"});
        CSVFileDto file = new CSVFileDto(new String[]{"VAR1", "VAR2"}, rows);

        List<ControlDto> controlDtos = validatorService.validate(file, rdmVariables);

        assertThat(controlDtos.stream().map(ControlDto::getMessage)).containsExactly("La variable IDPANELISTE n'existe pas dans le CSV");
    }

    @Test
    void testValidate_AllVariablesExist() {
        Set<String> rdmVariables = Set.of("VAR1", "VAR2");
        List<String[]> rows = new ArrayList<>();
        rows.add(new String[]{"1", "2", "3"});
        CSVFileDto file = new CSVFileDto(new String[]{"IDPANELISTE","VAR1", "VAR2"}, rows);

        List<ControlDto> controlDtos = validatorService.validate(file, rdmVariables);

        assertThat(controlDtos).isEmpty();
    }

    @Test
    void testValidate_VariablesMissingInRDM() {
        Set<String> rdmVariables = Set.of("VAR1", "VAR2");
        List<String[]> rows = new ArrayList<>();
        rows.add(new String[]{"1", "2", "3"});
        CSVFileDto file = new CSVFileDto(new String[]{"IDPANELISTE","VAR1", "VAR2", "VAR3"}, rows);

        List<ControlDto> controlDtos = validatorService.validate(file, rdmVariables);

        assertThat(controlDtos.stream().map(ControlDto::getMessage)).containsExactly("La variable VAR3 présente dans le CSV, n'existe pas dans RDM");
    }

    @Test
    void testValidate_VariablesMissingInCSV() {
        Set<String> rdmVariables = Set.of("VAR1", "VAR2", "VAR3");
        List<String[]> rows = new ArrayList<>();
        rows.add(new String[]{"1", "2", "3"});
        CSVFileDto file = new CSVFileDto(new String[]{"IDPANELISTE", "VAR1", "VAR2"}, rows);

        List<ControlDto> controlDtos = validatorService.validate(file, rdmVariables);

        assertThat(controlDtos.stream().map(ControlDto::getMessage)).containsExactly("La variable VAR3 présente dans RDM, n'existe pas dans le CSV");
    }

    @Test
    void testValidate_VariablesMissingInBoth() {
        Set<String> rdmVariables = Set.of("VAR1", "VAR2");
        List<String[]> rows = new ArrayList<>();
        rows.add(new String[]{"1", "2", "3"});
        CSVFileDto file = new CSVFileDto(new String[]{"IDPANELISTE", "VAR1", "VAR3"}, rows);

        List<ControlDto> controlDtos = validatorService.validate(file, rdmVariables);

        assertThat(controlDtos.stream().map(ControlDto::getMessage)).containsExactlyInAnyOrder(
                "La variable VAR3 présente dans le CSV, n'existe pas dans RDM",
                "La variable VAR2 présente dans RDM, n'existe pas dans le CSV"
        );
    }
}
