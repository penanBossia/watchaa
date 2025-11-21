package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.formstranslation;

import com.fasterxml.jackson.core.type.TypeReference;
import fr.mediametrie.panel.transverse.pivotpanel.TestUtils;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.FILE_LABEL_CAWI;
import static org.junit.jupiter.api.Assertions.*;

class BuildCAWIPivotStepTest {

    BuildCAWIPivotStep step = new BuildCAWIPivotStep();

    @Test
    void itShouldStopProcessWhenNoData() {
        // given
        Map<String, Map<String, String>> dataMap = Map.of();
        TranslationContext context = new TranslationContext();
        context.setSource(FILE_LABEL_CAWI);
        context.setDataMap(dataMap);

        // then
        assertTrue(step.process(context));
    }

    @Test
    void itShouldBuildCAWIPivot() throws Exception {
        // given
        String[] headers = {"IDCONTACT", "var", "tar", "xar"};
        String[] row1 =  {"idContact", "var_value", "tar_value", "xar_value"};
        List<String[]> rows = new ArrayList<>();
        rows.add(row1);
        final TranslationContext context = TestUtils.buildTranslationContext(headers, rows, FILE_LABEL_CAWI);
        List<PivotDto> expected =
                TestUtils.readObjectFromFile("json_objects/cawi_pivot.json", new TypeReference<>() {});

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