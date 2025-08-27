package fr.mediametrie.panel.transverse.pivotpanel.requester.internal;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.OperationalLinksDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.requester.external.RDMCaller;
import fr.mediametrie.panel.transverse.pivotpanel.requester.internal.mapper.RDMVariableMapper;
import fr.mediametrie.panel.transverse.pivotpanel.requester.internal.mapper.RDMVariableMapperImpl;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.TYPE_SYSTEM_ANIMATION;
import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.TYPE_SYSTEM_GFR;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.junit.jupiter.api.Assertions.*;

class RequesterServiceTest {

    private final RDMCaller rdmCaller = Mockito.mock(RDMCaller.class);
    private final RDMVariableMapper mapper = new RDMVariableMapperImpl();

    final RequesterService requesterService = new RequesterService(rdmCaller, mapper);

    @Test
    void getDataDictionaryBySource() {
        // given
        Mockito.when(rdmCaller.callVariableQuestionnaireApi("CATI", "25V1"))
                .thenReturn(getActualRDMVariables());

        List<Integer> idsANIMATIONVariables = List.of(12, 21, 42);

        Mockito.when(rdmCaller.callVariableQuestionnaireApi(idsANIMATIONVariables))
                .thenReturn(getANIMATIONRDMVariables());

        List<RDMVariableDto> expected = getExpectedRDMVariables();

        // when
        List<RDMVariableDto> result = requesterService.getDataDictionaryBySource("CATI", "25V1");

        // then
        assertEquals(6, result.size());
        assertThat(expected, containsInAnyOrder(result.toArray()));
    }

    private List<RDMVariableDto> getActualRDMVariables() {
        OperationalLinksDto link11 = OperationalLinksDto.builder()
                .targetvariableId(11)
                .targetVariableLabel("VAR11")
                .targetSystem(TYPE_SYSTEM_GFR)
                .build();
        OperationalLinksDto link12 = OperationalLinksDto.builder()
                .targetvariableId(12)
                .targetVariableLabel("VAR12")
                .targetSystem(TYPE_SYSTEM_ANIMATION)
                .build();
        OperationalLinksDto link21 = OperationalLinksDto.builder()
                .targetvariableId(21)
                .targetVariableLabel("VAR21")
                .targetSystem(TYPE_SYSTEM_ANIMATION)
                .build();
        OperationalLinksDto link31 = OperationalLinksDto.builder()
                .targetvariableId(31)
                .targetVariableLabel("VAR31")
                .targetSystem(TYPE_SYSTEM_GFR)
                .build();
        OperationalLinksDto link41 = OperationalLinksDto.builder()
                .targetvariableId(41)
                .targetVariableLabel("VAR41")
                .targetSystem(TYPE_SYSTEM_GFR)
                .build();
        OperationalLinksDto link42 = OperationalLinksDto.builder()
                .targetvariableId(42)
                .targetVariableLabel("VAR42")
                .targetSystem(TYPE_SYSTEM_ANIMATION)
                .build();
        RDMVariableDto.RDMVariableDtoBuilder questionnaireVar1 = RDMVariableDto.builder();
        RDMVariableDto.RDMVariableDtoBuilder questionnaireVar2 = RDMVariableDto.builder();
        RDMVariableDto.RDMVariableDtoBuilder questionnaireVar3 = RDMVariableDto.builder();
        RDMVariableDto.RDMVariableDtoBuilder questionnaireVar4 = RDMVariableDto.builder();

        questionnaireVar1.idVariable(1);
        questionnaireVar2.idVariable(2);
        questionnaireVar3.idVariable(3);
        questionnaireVar4.idVariable(4);
        questionnaireVar1.operationalLinks(List.of(link11, link12));
        questionnaireVar2.operationalLinks(List.of(link21));
        questionnaireVar3.operationalLinks(List.of(link31));
        questionnaireVar4.operationalLinks(List.of(link41, link42));

        return List.of(questionnaireVar1.build(), questionnaireVar2.build(),
                questionnaireVar3.build(), questionnaireVar4.build());
    }

    private List<RDMVariableDto> getANIMATIONRDMVariables() {
        RDMVariableDto.RDMVariableDtoBuilder questionnaireVar12 = RDMVariableDto.builder();
        RDMVariableDto.RDMVariableDtoBuilder questionnaireVar21 = RDMVariableDto.builder();
        RDMVariableDto.RDMVariableDtoBuilder questionnaireVar42 = RDMVariableDto.builder();

        questionnaireVar12.idVariable(12);
        questionnaireVar21.idVariable(21);
        questionnaireVar42.idVariable(42);

        questionnaireVar12.sourceEntityType("foyer__c");
        questionnaireVar21.sourceEntityType("contact__c");
        questionnaireVar42.sourceEntityType("equipment__c");

        return List.of(questionnaireVar12.build(), questionnaireVar21.build(), questionnaireVar42.build());
    }

    private List<RDMVariableDto> getExpectedRDMVariables() {
        RDMVariableDto.RDMVariableDtoBuilder questionnaireVar11 = RDMVariableDto.builder();
        RDMVariableDto.RDMVariableDtoBuilder questionnaireVar12 = RDMVariableDto.builder();
        RDMVariableDto.RDMVariableDtoBuilder questionnaireVar21 = RDMVariableDto.builder();
        RDMVariableDto.RDMVariableDtoBuilder questionnaireVar31 = RDMVariableDto.builder();
        RDMVariableDto.RDMVariableDtoBuilder questionnaireVar41 = RDMVariableDto.builder();
        RDMVariableDto.RDMVariableDtoBuilder questionnaireVar42 = RDMVariableDto.builder();

        questionnaireVar11.targetVariableId(11);
        questionnaireVar12.targetVariableId(12);
        questionnaireVar21.targetVariableId(21);
        questionnaireVar31.targetVariableId(31);
        questionnaireVar41.targetVariableId(41);
        questionnaireVar42.targetVariableId(42);

        questionnaireVar11.targetLabel("VAR11");
        questionnaireVar12.targetLabel("VAR12");
        questionnaireVar21.targetLabel("VAR21");
        questionnaireVar31.targetLabel("VAR31");
        questionnaireVar41.targetLabel("VAR41");
        questionnaireVar42.targetLabel("VAR42");

        questionnaireVar12.targetEntityType("foyer__c");
        questionnaireVar21.targetEntityType("contact__c");
        questionnaireVar42.targetEntityType("equipment__c");

        questionnaireVar11.targetSystem(TYPE_SYSTEM_GFR);
        questionnaireVar12.targetSystem(TYPE_SYSTEM_ANIMATION);
        questionnaireVar21.targetSystem(TYPE_SYSTEM_ANIMATION);
        questionnaireVar31.targetSystem(TYPE_SYSTEM_GFR);
        questionnaireVar41.targetSystem(TYPE_SYSTEM_GFR);
        questionnaireVar42.targetSystem(TYPE_SYSTEM_ANIMATION);

        return List.of(questionnaireVar11.build(), questionnaireVar12.build(), questionnaireVar21.build(),
                questionnaireVar31.build(), questionnaireVar41.build(), questionnaireVar42.build());
    }
}