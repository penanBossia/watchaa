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

import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.FILE_LABEL_CATI;
import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.FILE_LABEL_CAWI;
import static org.assertj.core.api.Assertions.assertThat;

@ApplicationModuleTest
public class ValidatorServiceTest {

    @Autowired
    private ValidatorService validatorService;


    @Test
    void testValidateMissingIDPANELISTE() {
        Set<String> rdmVariables = Set.of("VAR");
        List<String[]> rows = new ArrayList<>();
        rows.add(new String[]{"1", "2"});
        CSVFileDto file = new CSVFileDto(new String[]{"VAR1", "VAR2"}, rows);

        List<ControlDto> controlDtoList = validatorService.validate(FILE_LABEL_CATI, file, rdmVariables);

        assertThat(controlDtoList.stream().map(ControlDto::getMessage)).containsExactly("La variable IDPANELISTE n'existe pas dans le CSV");
    }

    @Test
    void testValidateMissingIDCONTACT() {
        Set<String> rdmVariables = Set.of("VAR");
        List<String[]> rows = new ArrayList<>();
        rows.add(new String[]{"1", "2"});
        CSVFileDto file = new CSVFileDto(new String[]{"VAR1", "VAR2"}, rows);

        List<ControlDto> controlDtoList = validatorService.validate(FILE_LABEL_CAWI, file, rdmVariables);

        assertThat(controlDtoList.stream().map(ControlDto::getMessage)).containsExactly("La variable IDCONTACT n'existe pas dans le CSV");
    }

    @Test
    void testValidateAllVariablesExist() {
        Set<String> rdmVariables = Set.of("VAR");
        List<String[]> rows = new ArrayList<>();
        rows.add(new String[]{"1", "2", "3"});
        CSVFileDto file = new CSVFileDto(new String[]{"IDPANELISTE","VAR1", "VAR2"}, rows);

        List<ControlDto> controlDtoList = validatorService.validate(FILE_LABEL_CATI, file, rdmVariables);

        assertThat(controlDtoList).isEmpty();
    }

    @Test
    void testValidateVariablesMissingInRDM() {
        Set<String> rdmVariables = Set.of("VAR");
        List<String[]> rows = new ArrayList<>();
        rows.add(new String[]{"1", "2", "3"});
        CSVFileDto file = new CSVFileDto(new String[]{"IDPANELISTE","VAR1", "VAR2", "TAR3"}, rows);

        List<ControlDto> controlDtoList = validatorService.validate(FILE_LABEL_CATI, file, rdmVariables);

        assertThat(controlDtoList.stream().map(ControlDto::getMessage)).containsExactly("La variable TAR présente dans le CSV, n'existe pas dans RDM");
    }
}
