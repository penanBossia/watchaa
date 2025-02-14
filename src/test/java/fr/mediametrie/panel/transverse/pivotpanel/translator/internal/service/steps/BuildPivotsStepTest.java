package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import fr.mediametrie.panel.transverse.pivotpanel.TestUtils;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@ExtendWith(SpringExtension.class)
class BuildPivotsStepTest {

    final BuildPivotsStep step = new BuildPivotsStep();

    @Test
    void itShouldBuildPivot() {
        // given
        final TranslationContext context = TestUtils.buildTranslationContext(false, false, false);
        final PivotDto expected = TestUtils.createPivotObject(false);

        // when
        final boolean halt = step.process(context);
        // then
        assertThat(halt).isFalse();
        assertThat(context.getPivotDtoList().getFirst()).usingRecursiveAssertion().isEqualTo(expected);
    }
}