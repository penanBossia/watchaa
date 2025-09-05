package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.systemtranslation;

import fr.mediametrie.panel.transverse.pivotpanel.TestUtils;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.mapper.PivotDtoMapper;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.mapper.PivotDtoMapperImpl;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.SystemTranslationContext;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ClonePivotsStepTest {

    private final PivotDtoMapper mapper = new PivotDtoMapperImpl();

    final ClonePivotsStep clonePivotsStep = new ClonePivotsStep(mapper);

    @Test
    void itShouldHaltCloneProcess() {
        // given
        SystemTranslationContext request1 = new SystemTranslationContext();
        SystemTranslationContext request2 = new SystemTranslationContext();

        request1.setSourcePivots(new ArrayList<>());

        // then
        assertTrue(clonePivotsStep.process(request1));
        assertTrue(clonePivotsStep.process(request2));
    }

    @Test
    void itShouldClonePivots() {
        // given
        PivotDto actualPivotDto = TestUtils.buildPivot();
        SystemTranslationContext request = new SystemTranslationContext();
        request.setSourcePivots(List.of(actualPivotDto));

        // when
        boolean halt = clonePivotsStep.process(request);

        // then
        assertFalse(halt);
        PivotDto expected = request.getTargetPivots().getFirst();
        assertNotNull(expected);
        assertNotSame(expected, actualPivotDto);
        assertEquals(actualPivotDto, expected);
    }

}