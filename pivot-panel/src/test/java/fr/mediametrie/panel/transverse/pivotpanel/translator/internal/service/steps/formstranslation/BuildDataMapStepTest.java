package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.formstranslation;

import com.fasterxml.jackson.core.type.TypeReference;
import fr.mediametrie.panel.transverse.pivotpanel.TestUtils;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.CSVFileDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class BuildDataMapStepTest {

    BuildDataMapStep step = new BuildDataMapStep();

    @Test
    void itShouldBuildDataMap() throws Exception {
        // given
        String[] headers = {"IDPANELISTE","NPF","SEXE1","ANNE1","SEXE2","ANNE2","SEXE3","ANNE3","PDR","VILLE","NBTV_TOTAL"};
        String[] row1 =  {"5385243","1","1","1980","","","","","1","AMIENS","1"};
        String[] row2 =  {"9054511","2","1","1990","2","1995","","","2","THIES","2"};
        List<String[]> rows = List.of(row1, row2);
        TranslationContext context = new TranslationContext();
        CSVFileDto csvFileDto = new CSVFileDto(headers, rows);
        context.setCsvFileDto(csvFileDto);

        Map<String, Map<String, String>> expected =
                TestUtils.readObjectFromFile("json_objects/data_map.json", new TypeReference<>() {});

        // when
        boolean halt = step.process(context);

        // then
        assertFalse(halt);
        assertEquals(expected, context.getDataMap());
    }

}