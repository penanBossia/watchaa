package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import fr.mediametrie.panel.transverse.pivotpanel.TestUtils;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotPropertyDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

import static fr.mediametrie.panel.transverse.pivotpanel.common.ModuleConstants.GPAN;
import static fr.mediametrie.panel.transverse.pivotpanel.common.ModuleConstants.SALESFORCE;

class ExtractEventsStepTest {

    final ExtractEventsStep step = new ExtractEventsStep();

    @Test
    void itShouldExtractEvents() {
        // given
        final TranslationContext context = TestUtils.buildTranslationContext(true, true, true);
        final PivotDto expectedPivotForGPAN = new PivotDto("1");
        final PivotDto expectedPivotForSF = new PivotDto("1");
        final PivotDto childForGPAN = new PivotDto("1");
        final PivotDto childForSF = new PivotDto("1");
        final PivotPropertyDto propertyForGPAN = new PivotPropertyDto("2", GPAN, null);
        final PivotPropertyDto propertyForSF = new PivotPropertyDto("3", SALESFORCE, null);
        final PivotPropertyDto childPropertyForGPAN = new PivotPropertyDto("02", GPAN, "IND_NUM");
        final PivotPropertyDto childPropertyForSF = new PivotPropertyDto("PARENT", SALESFORCE, "IND_NUM");
        childForGPAN.getProperties().put("SEXE", childPropertyForGPAN);
        childForSF.getProperties().put("LIEN", childPropertyForSF);
        expectedPivotForGPAN.getProperties().put("VAR1", propertyForGPAN);
        expectedPivotForSF.getProperties().put("VAR2", propertyForSF);
        expectedPivotForGPAN.setChildren(List.of(childForGPAN));
        expectedPivotForSF.setChildren(List.of(childForSF));
        // when
        final boolean halt = step.process(context);
        // then
        Assertions.assertThat(halt).isFalse();
        final PivotDto actualPivotForGPAN = context.getPivotGPANEvent().pivotDtoList().getFirst();
        final PivotDto actualPivotForSF = context.getPivotSFEvent().pivotDtoList().getFirst();
        Assertions.assertThat(actualPivotForGPAN).usingRecursiveComparison().isEqualTo(expectedPivotForGPAN);
        Assertions.assertThat(actualPivotForSF).usingRecursiveComparison().isEqualTo(expectedPivotForSF);

    }

}