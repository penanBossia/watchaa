package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import fr.mediametrie.panel.transverse.pivotpanel.TestUtils;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class FillPivotChildrenStepTest {

    final FillPivotChildrenStep step = new FillPivotChildrenStep();

    @Test
    void itShouldFillPivotChildren() {
        // given
        final TranslationContext context = TestUtils.buildTranslationContext(true, true, false);
        final PivotDto expected = TestUtils.createPivotObject(true);
        TestUtils.fillPivotObject(expected);
        // when
        final boolean halt = step.process(context);
        // then
        assertThat(halt).isFalse();
        assertThat(context.getPivotDtoList().getFirst()).usingRecursiveAssertion().isEqualTo(expected);
    }
}