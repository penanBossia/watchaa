package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.systemtranslation;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.TypeSystem;
import fr.mediametrie.panel.transverse.pivotpanel.common.port.RequesterInterface;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.SystemTranslationContext;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class BuildDictionaryMapStepTest {

    private final RequesterInterface requester = Mockito.mock(RequesterInterface.class);

    final BuildDictionaryMapStep getVariablesFromRDMStep = new BuildDictionaryMapStep(requester);

    @Test
    void itShouldGetVariablesFromRDM() {
        // given
        SystemTranslationContext request = new SystemTranslationContext();
        request.setSourceSystem(TypeSystem.ANIMATION);
        request.setTargetSystem(TypeSystem.GFR);

        Mockito.when(requester.getFilteredDataDictionaryForSystems(TypeSystem.ANIMATION.name(), TypeSystem.GFR.name()))
                .thenReturn(getSystemVariablesFromRDM());

        RDMVariableDto var1 = RDMVariableDto.builder()
                .targetLabel("TARGET_VAR1")
                .sourceLabel("SOURCE_VAR1")
                .build();
        RDMVariableDto var2 = RDMVariableDto.builder()
                .idVariable(2)
                .targetVariableId(21)
                .targetLabel("TARGET_VAR2")
                .sourceLabel("SOURCE_VAR2")
                .build();
        Map<String, RDMVariableDto> expectedMap = Map.of("SOURCE_VAR1", var1, "SOURCE_VAR2", var2);

        // when
        boolean halt = getVariablesFromRDMStep.process(request);

        // then
        assertFalse(halt);
        assertEquals(expectedMap, request.getDictionnaryMap());
    }

    private List<RDMVariableDto> getSystemVariablesFromRDM() {

        RDMVariableDto.RDMVariableDtoBuilder variable1 = RDMVariableDto.builder();
        RDMVariableDto.RDMVariableDtoBuilder variable2 = RDMVariableDto.builder();

        variable1.sourceLabel("SOURCE_VAR1");
        variable1.targetLabel("TARGET_VAR1");

        variable2.idVariable(2);
        variable2.targetVariableId(21);
        variable2.sourceLabel("SOURCE_VAR2");
        variable2.targetLabel("TARGET_VAR2");

        return List.of(variable1.build(), variable2.build());
    }
}