package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.formstranslation;

import com.fasterxml.jackson.core.type.TypeReference;
import fr.mediametrie.panel.transverse.pivotpanel.TestUtils;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.FILE_LABEL_CATI;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

class BuildCATIPivotStepTest {

    BuildCATIPivotStep step = new BuildCATIPivotStep();

    @Test
    void itShouldStopProcessWhenNoData() {
        // given
        Map<String, Map<String, String>> dataMap = Map.of();
        TranslationContext context = new TranslationContext();
        context.setSource(FILE_LABEL_CATI);
        context.setDataMap(dataMap);

        // then
        Assertions.assertTrue(step.process(context));
    }

    @Test
    void itShouldBuildCATIPivot() throws Exception {
        // given
        String[] headers = {"IDPANELISTE","NPF", "PDR", "IND_AIP", "test", "tata", "toto1", "toto2", "titiPDR", "titiREP"};
        String[] row1 =  {"1", "2", "1", "2", "test_value", "tata_value", "toto1_value", "toto2_value", "titi_pdr_value", "titi_rep_value"};
        List<String[]> rows = new ArrayList<>();
        rows.add(row1);
        final TranslationContext context = TestUtils.buildTranslationContext(headers, rows, FILE_LABEL_CATI);
        List<PivotDto> expected =
                TestUtils.readObjectFromFile("json_objects/cati_pivot.json", new TypeReference<>() {});

        // when
        boolean halt = step.process(context);

        // then
        assertFalse(halt);
        List<PivotDto> actual = context.getPivotDtoList();
        assertEquals(expected.size(), actual.size());
        List<PivotDto.PivotObject> expectedObjects = expected.getFirst().getObjects();
        List<PivotDto.PivotObject> actualObjects = actual.getFirst().getObjects();
        // vérification de l'ordre des objets
        for (int i = 0; i < expectedObjects.size(); i++) {
            assertEquals(expectedObjects.get(i), actualObjects.get(i));
        }
    }
}