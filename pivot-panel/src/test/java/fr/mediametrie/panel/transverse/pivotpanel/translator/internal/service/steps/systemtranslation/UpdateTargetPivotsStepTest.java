package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.systemtranslation;

import fr.mediametrie.panel.transverse.pivotpanel.TestUtils;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.TypeSystem;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.SystemTranslationContext;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class UpdateTargetPivotsStepTest {

    final UpdateTargetPivotsStep step = new UpdateTargetPivotsStep();

    @Test
    void itShouldUpdateTargetPivots() {
        // given
        PivotDto actual = TestUtils.buildPivot();
        // les fields individus field13 et field21 ne sont pas mappés
        Map<String, String> labelsMap = Map.of("fieldF1", "fieldF_target1", "fieldF2", "fieldF_target2",
                "fieldI11", "fieldI_target11", "fieldI12", "fieldI_target12", "fieldI22", "fieldI_target22",
                "fieldE1", "fieldE_target1");
        SystemTranslationContext request = new SystemTranslationContext();
        request.setTargetPivots(List.of(actual));
        request.setLabelsMap(labelsMap);
        request.setTargetSystem(TypeSystem.GFR);

        // when
        boolean halt = step.process(request);

        // then
        assertFalse(halt);
        List<PivotDto.Variable> foyerVariables = actual.getVariables();
        List<String> foyerVariablesFields = foyerVariables.stream().map(PivotDto.Variable::getField).toList();
        List<PivotDto.Variable> individu1Variables = actual.getIndividus().getFirst().getVariables();
        List<String> individu1VariablesFields = individu1Variables.stream().map(PivotDto.Variable::getField).toList();
        List<PivotDto.Variable> individu2Variables = actual.getIndividus().getLast().getVariables();
        List<String> individu2VariablesFields = individu2Variables.stream().map(PivotDto.Variable::getField).toList();
        List<PivotDto.Variable> equipementVariables = actual.getEquipements().getFirst().getVariables();
        List<String> equipementVariablesFields = equipementVariables.stream().map(PivotDto.Variable::getField).toList();

        assertEquals(2, foyerVariablesFields.size());
        Assertions.assertThat(foyerVariablesFields).isEqualTo(List.of("fieldF_target1", "fieldF_target2"));
        assertEquals(3, individu1Variables.size());
        Assertions.assertThat(individu1VariablesFields).containsAll(List.of("fieldI_target11", "fieldI_target12"));
        assertEquals(2, individu2Variables.size());
        Assertions.assertThat(individu2VariablesFields).containsAll(List.of("fieldI_target22"));
        assertEquals(1, equipementVariablesFields.size());
        Assertions.assertThat(equipementVariablesFields).isEqualTo(List.of("fieldE_target1"));

    }
}