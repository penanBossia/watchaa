package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import fr.mediametrie.panel.transverse.pivotpanel.TestUtils;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.*;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(SpringExtension.class)
public class BuildCawiStepTest {

    final BuildCawiStep buildCawiStep = new BuildCawiStep();

    @Test
    void itShoudBuildPivotFromCawi(){

        String[] headers = {"IDCONTACT", "test", "toto", "tata", "titi"};
        String[] row1 =  {"1SF", "1", "1","1", "1"};
        List<String[]> rows = new ArrayList<>();
        rows.add(row1);
        final TranslationContext context = TestUtils.buildTranslationContext(headers, rows, FILE_LABEL_CAWI2);
        final PivotDto expected = new PivotDto();
        expected.setVariables(List.of(new PivotDto.Variable("varGFR1", "1", ENTITY_FOYER, TYPE_SYSTEM_GFR),
                new PivotDto.Variable("varSF1", "1", "table1", TYPE_SYSTEM_ANIMATION)));
        PivotDto.PivotIndividuDto ind1 = new PivotDto.PivotIndividuDto();
        ind1.setIdIndividuSF("1F");
        ind1.setVariables(List.of(new PivotDto.Variable("varGFR2", "1", ENTITY_INDIVIDU, TYPE_SYSTEM_GFR),
                new PivotDto.Variable("varSF2", "1", "table2", TYPE_SYSTEM_ANIMATION)));
        expected.setIndividus(List.of(ind1));
        final boolean halt = buildCawiStep.process(context);
        // then
        assertThat(halt).isFalse();
        assertThat(context.getPivotDtoList().getFirst().getVariables().containsAll(expected.getVariables())).isTrue();
        assertEquals(context.getPivotDtoList().getFirst().getVariables().size(), expected.getVariables().size());
        assertThat(context.getPivotDtoList().getFirst().getIndividus().getFirst().getVariables().containsAll(expected.getIndividus().getFirst().getVariables())).isTrue();
        assertEquals(context.getPivotDtoList().getFirst().getIndividus().getFirst().getVariables().size(), expected.getIndividus().getFirst().getVariables().size());


    }

}
