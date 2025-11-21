package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.formstranslation;

import com.fasterxml.jackson.core.type.TypeReference;
import fr.mediametrie.panel.transverse.pivotpanel.TestUtils;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotGFREvent;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotANIMATIONEvent;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ExtractEventsStepTest {

    ExtractEventsStep step = new ExtractEventsStep();

    @Test
    void itShouldExtractEvents() throws Exception {
        // given
        List<PivotDto> pivotDtoList =
                TestUtils.readObjectFromFile("json_objects/cati_pivot.json", new TypeReference<>() {});
        TranslationContext context = new TranslationContext();
        context.setSource("CATI");
        context.setPivotDtoList(pivotDtoList);
        PivotGFREvent expectedGFREvent =
                TestUtils.readObjectFromFile("json_objects/gpan_event.json", new TypeReference<>() {});
        PivotANIMATIONEvent expectedANIMATIONEvent =
                TestUtils.readObjectFromFile("json_objects/sf_event.json", new TypeReference<>() {});

        // when
        boolean halt = step.process(context);

        // then
        assertFalse(halt);
        assertEquals(expectedGFREvent, context.getPivotGFREvent());
        assertEquals(expectedANIMATIONEvent, context.getPivotANIMATIONEvent());

    }
}