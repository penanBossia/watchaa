package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import fr.mediametrie.panel.transverse.pivotpanel.TestUtils;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

class ExtractEventsStepTest {

    final ExtractEventsStep step = new ExtractEventsStep();


    @Test
    void itShouldExtractEvents() {
        // given
        String[] headers = {"IDCONTACT", "test", "toto", "tata", "titi"};
        String[] row1 =  {"1SF", "1", "1","1", "1"};
        List<String[]> rows = new ArrayList<>();
        rows.add(row1);
        final TranslationContext context = TestUtils.buildTranslationContext(headers, rows, Constants.FILE_LABEL_CAWI2);
        final PivotDto pivotDto = new PivotDto();
        pivotDto.setVariables(List.of(new PivotDto.Variable("varGpan1", "1", "FOYER", Constants.TYPE_SYSTEM_GFR),
                new PivotDto.Variable("varSF1", "1", "table1", Constants.TYPE_SYSTEM_ANIMATION)));
        PivotDto.PivotIndividuDto ind1 = new PivotDto.PivotIndividuDto();
        ind1.setIdIndividuSF("1F");
        ind1.setVariables(List.of(new PivotDto.Variable("varGpan2", "1", "INDIVIDU", Constants.TYPE_SYSTEM_GFR),
                new PivotDto.Variable("varSF2", "1", "table2", Constants.TYPE_SYSTEM_ANIMATION)));
        pivotDto.setIndividus(List.of(ind1));
        context.setPivotDtoList(List.of(pivotDto));

        PivotDto pivotGpan = new PivotDto();
        pivotGpan.setVariables(List.of(new PivotDto.Variable("varGpan1", "1", "FOYER", Constants.TYPE_SYSTEM_GFR)));
        PivotDto.PivotIndividuDto indPivotGpan = new PivotDto.PivotIndividuDto();
        indPivotGpan.setIdIndividuSF("1F");
        indPivotGpan.setVariables(List.of(new PivotDto.Variable("varGpan2", "1", "INDIVIDU", Constants.TYPE_SYSTEM_GFR)));
        pivotGpan.setIndividus(List.of(indPivotGpan));

        PivotDto pivotSF = new PivotDto();
        pivotSF.setVariables(List.of(new PivotDto.Variable("varSF1", "1", "table1", Constants.TYPE_SYSTEM_ANIMATION)));
        PivotDto.PivotIndividuDto indSF = new PivotDto.PivotIndividuDto();
        indSF.setIdIndividuSF("1F");
        indSF.setVariables(List.of(new PivotDto.Variable("varSF2", "1", "table2", Constants.TYPE_SYSTEM_ANIMATION)));
        pivotSF.setIndividus(List.of(indSF));

        step.process(context);

        final boolean halt = step.process(context);
        Assertions.assertFalse(halt);
        PivotDto actualGpan = context.getPivotGPANEvent().pivotDtoList().getFirst();
        PivotDto actualSF = context.getPivotSFEvent().pivotDtoList().getFirst();


        assertThat(actualGpan.getVariables().containsAll(pivotGpan.getVariables())).isTrue();
        assertEquals(actualGpan.getVariables().size(), pivotGpan.getVariables().size());
        assertThat(actualSF.getVariables().containsAll(pivotSF.getVariables())).isTrue();
        assertEquals(actualSF.getVariables().size(), pivotSF.getVariables().size());

        assertThat(actualGpan.getIndividus().getFirst().getVariables().containsAll(pivotGpan.getIndividus().getFirst().getVariables())).isTrue();
        assertEquals(actualGpan.getIndividus().getFirst().getVariables().size(), pivotGpan.getIndividus().getFirst().getVariables().size());
        assertEquals(actualGpan.getIndividus().getFirst().getIdIndividuSF(), pivotGpan.getIndividus().getFirst().getIdIndividuSF());

        assertThat(actualSF.getIndividus().getFirst().getVariables().containsAll(pivotSF.getIndividus().getFirst().getVariables())).isTrue();
        assertEquals(actualSF.getIndividus().getFirst().getVariables().size(), pivotSF.getIndividus().getFirst().getVariables().size());
        assertEquals(actualSF.getIndividus().getFirst().getIdIndividuSF(), pivotSF.getIndividus().getFirst().getIdIndividuSF());

    }

}
