package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import fr.mediametrie.panel.transverse.pivotpanel.TestUtils;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@ExtendWith(SpringExtension.class)
public class BuildCatiHouseholdStepTest {

    final BuildCatiHouseholdStep buildCatiHouseholdStep = new BuildCatiHouseholdStep();

    @Test
    void shoudlBuildCatiHouseholdStep() {
        String[] headers = {"IDPANELISTE","NPF", "test", "toto", "tata", "titi"};
        String[] row1 =  {"1", "2", "1","1", "1"};
        List<String[]> rows = new ArrayList<>();
        rows.add(row1);
        final TranslationContext context = TestUtils.buildTranslationContext(headers, rows, FILE_LABEL_CATI1);
        final PivotDto expected = new PivotDto();
        expected.setVariables(List.of(new PivotDto.Variable("varGFR1", "1", ENTITY_FOYER, TYPE_SYSTEM_GFR),
                new PivotDto.Variable("varSF1", "1", "table1", TYPE_SYSTEM_ANIMATION)));
        expected.setIndividus(List.of(new PivotDto.PivotIndividuDto(), new PivotDto.PivotIndividuDto()));

        final boolean alt = buildCatiHouseholdStep.process(context);

        PivotDto actual = context.getPivotDtoList().getFirst();

        assertThat(actual.getVariables().containsAll(expected.getVariables())).isTrue();
        Assertions.assertEquals(actual.getVariables().size(), expected.getVariables().size());
        Assertions.assertEquals(actual.getIndividus().size(), expected.getIndividus().size());
        assertThat(actual.getIndividus().getFirst().getVariables().isEmpty()).isTrue();
    }

}
