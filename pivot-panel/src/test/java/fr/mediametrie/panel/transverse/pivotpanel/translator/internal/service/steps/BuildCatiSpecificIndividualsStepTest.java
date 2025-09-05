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
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@ExtendWith(SpringExtension.class)
public class BuildCatiSpecificIndividualsStepTest {

    final BuildCatiSpecificIndividualsStep step = new BuildCatiSpecificIndividualsStep();

    @Test
    void shouldBuildSpecificIndividualData() {

        Map<String, String> foyerMap = Map.of("IDPANELISTE", "1",
                "NPF", "2",
                "PDR", "1",
                "IND_AIP", "2",
                "test", "1",
                "toto", "1",
                "tata", "1",
                "titi", "1",
                "varREP", "3",
                "xarPDR", "5");
        Map<String, Map<String, String>> dataMap = Map.of("1", foyerMap);
        final TranslationContext context = TestUtils.buildTranslationContext(FILE_LABEL_CATI1, dataMap);
        final PivotDto pivotDto = new PivotDto();
        pivotDto.setIdFoyer("1");
        pivotDto.setIndividus(List.of(new PivotDto.PivotIndividuDto(), new PivotDto.PivotIndividuDto()));
        context.setPivotDtoList(List.of(pivotDto));

        PivotDto expected = new PivotDto();
        pivotDto.setIdFoyer("1");
        PivotDto.PivotIndividuDto ind1 = new PivotDto.PivotIndividuDto();
        ind1.setVariables(List.of(new PivotDto.Variable("varGFR3", "3", ENTITY_INDIVIDU, TYPE_SYSTEM_GFR)));
        PivotDto.PivotIndividuDto ind2 = new PivotDto.PivotIndividuDto();
        ind2.setVariables(List.of(new PivotDto.Variable("xarSF4", "5", "table4", TYPE_SYSTEM_ANIMATION)));
        expected.setIndividus(List.of(ind2, ind1));

        boolean halt = step.process(context);
        Assertions.assertFalse(halt);
        PivotDto actual = context.getPivotDtoList().getFirst();

        assertThat(actual.getVariables().containsAll(expected.getVariables())).isTrue();
        Assertions.assertEquals(actual.getVariables().size(), expected.getVariables().size());

        assertThat(actual.getIndividus().getFirst().getVariables().containsAll(expected.getIndividus().getFirst().getVariables())).isTrue();
        Assertions.assertEquals(actual.getIndividus().getFirst().getVariables().size(), expected.getIndividus().getFirst().getVariables().size());
        assertThat(actual.getIndividus().getLast().getVariables().containsAll(expected.getIndividus().getLast().getVariables())).isTrue();
        Assertions.assertEquals(actual.getIndividus().getLast().getVariables().size(), expected.getIndividus().getLast().getVariables().size());
    }
}
