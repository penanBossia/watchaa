package fr.mediametrie.panel.transverse.pivotpanel.requester.internal;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.OperationalLinksDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.requester.external.RDMCaller;
import fr.mediametrie.panel.transverse.pivotpanel.requester.internal.mapper.RDMVariableMapper;
import fr.mediametrie.panel.transverse.pivotpanel.requester.internal.mapper.RDMVariableMapperImpl;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.TYPE_SYSTEM_ANIMATION;
import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.TYPE_SYSTEM_GFR;
import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.TYPE_SYSTEM_QUESTIONNAIRE;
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

        List<Integer> idsVariablesWithANIMATIONLink = List.of(12, 21, 42);

        Mockito.when(rdmCaller.callVariableQuestionnaireApi(idsVariablesWithANIMATIONLink))
                .thenReturn(getANIMATIONRDMVariables());

        List<RDMVariableDto> expected = getExpectedRDMVariables();

        // when
        List<RDMVariableDto> result = requesterService.getDataDictionaryBySource("CATI", "25V1");

        // then
        assertEquals(expected.size(), result.size());
        assertThat(expected, containsInAnyOrder(result.toArray()));
    }



    @Test
    void getFilteredDataDictionaryForSystems() {
        // given
        Mockito.when(rdmCaller.callVariableForSystem(TYPE_SYSTEM_ANIMATION)).thenReturn(getActualANIMATIONVariables());

        List<RDMVariableDto> expected = getExpectedLinkedVariables();

        // when
        List<RDMVariableDto> result = requesterService.getFilteredDataDictionaryForSystems(TYPE_SYSTEM_ANIMATION, TYPE_SYSTEM_GFR);

        // then
        assertEquals(3, result.size());
        Assertions.assertThat(expected)
                .usingRecursiveComparison()
                .ignoringFields("idVariable")
                .isEqualTo(result);


    }

    private List<RDMVariableDto> getActualRDMVariables() {
        OperationalLinksDto link11 = OperationalLinksDto.builder()
                .targetVariableId(11)
                .targetVariableLabel("VAR11")
                .targetSystem(TYPE_SYSTEM_GFR)
                .build();
        OperationalLinksDto link12 = OperationalLinksDto.builder()
                .targetVariableId(12)
                .targetVariableLabel("VAR12")
                .targetSystem(TYPE_SYSTEM_ANIMATION)
                .build();
        OperationalLinksDto link21 = OperationalLinksDto.builder()
                .targetVariableId(21)
                .targetVariableLabel("VAR21")
                .targetSystem(TYPE_SYSTEM_ANIMATION)
                .build();
        OperationalLinksDto link31 = OperationalLinksDto.builder()
                .targetVariableId(31)
                .targetVariableLabel("VAR31")
                .targetSystem(TYPE_SYSTEM_GFR)
                .build();
        OperationalLinksDto link41 = OperationalLinksDto.builder()
                .targetVariableId(41)
                .targetVariableLabel("VAR41")
                .targetSystem(TYPE_SYSTEM_GFR)
                .build();
        OperationalLinksDto link42 = OperationalLinksDto.builder()
                .targetVariableId(42)
                .targetVariableLabel("VAR42")
                .targetSystem(TYPE_SYSTEM_ANIMATION)
                .build();
        RDMVariableDto.RDMVariableDtoBuilder questionnaireVar1 = RDMVariableDto.builder();
        RDMVariableDto.RDMVariableDtoBuilder questionnaireVar2 = RDMVariableDto.builder();
        RDMVariableDto.RDMVariableDtoBuilder questionnaireVar3 = RDMVariableDto.builder();
        RDMVariableDto.RDMVariableDtoBuilder questionnaireVar4 = RDMVariableDto.builder();

        questionnaireVar1.id(1).idVariable(1);
        questionnaireVar2.id(2).idVariable(2);
        questionnaireVar3.id(3).idVariable(3);
        questionnaireVar4.id(4).idVariable(4);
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

        questionnaireVar12.id(12).idVariable(12);
        questionnaireVar21.id(21).idVariable(21);
        questionnaireVar42.id(42).idVariable(42);

        questionnaireVar12.sourceEntityType("foyer__c");
        questionnaireVar21.sourceEntityType("contact__c");
        questionnaireVar42.sourceEntityType("equipment__c");

        return List.of(questionnaireVar12.build(), questionnaireVar21.build(), questionnaireVar42.build());
    }

    private List<RDMVariableDto> getExpectedRDMVariables() {
        RDMVariableDto.RDMVariableDtoBuilder questionnaireVar12 = RDMVariableDto.builder();
        RDMVariableDto.RDMVariableDtoBuilder questionnaireVar21 = RDMVariableDto.builder();
        RDMVariableDto.RDMVariableDtoBuilder questionnaireVar31 = RDMVariableDto.builder();
        RDMVariableDto.RDMVariableDtoBuilder questionnaireVar42 = RDMVariableDto.builder();

        questionnaireVar12.targetVariableId(12);
        questionnaireVar21.targetVariableId(21);
        questionnaireVar31.targetVariableId(31);
        questionnaireVar42.targetVariableId(42);

        questionnaireVar12.targetLabel("VAR12");
        questionnaireVar21.targetLabel("VAR21");
        questionnaireVar31.targetLabel("VAR31");
        questionnaireVar42.targetLabel("VAR42");

        questionnaireVar12.targetEntityType("foyer__c");
        questionnaireVar21.targetEntityType("contact__c");
        questionnaireVar42.targetEntityType("equipment__c");

        questionnaireVar12.targetSystem(TYPE_SYSTEM_ANIMATION);
        questionnaireVar21.targetSystem(TYPE_SYSTEM_ANIMATION);
        questionnaireVar31.targetSystem(TYPE_SYSTEM_GFR);
        questionnaireVar42.targetSystem(TYPE_SYSTEM_ANIMATION);

        return List.of(questionnaireVar12.build(), questionnaireVar21.build(),
                questionnaireVar31.build(), questionnaireVar42.build());
    }

    private List<RDMVariableDto> getActualANIMATIONVariables() {
        OperationalLinksDto link11 = OperationalLinksDto.builder()
                .targetVariableId(11)
                .targetVariableLabel("VAR11")
                .targetSystem(TYPE_SYSTEM_GFR)
                .build();
        OperationalLinksDto link12 = OperationalLinksDto.builder()
                .targetVariableId(12)
                .targetVariableLabel("VAR12")
                .targetSystem(TYPE_SYSTEM_QUESTIONNAIRE)
                .build();
        OperationalLinksDto link21 = OperationalLinksDto.builder()
                .targetVariableId(21)
                .targetVariableLabel("VAR21")
                .targetSystem(TYPE_SYSTEM_GFR)
                .build();
        OperationalLinksDto link31 = OperationalLinksDto.builder()
                .targetVariableId(31)
                .targetVariableLabel("VAR31")
                .targetSystem(TYPE_SYSTEM_QUESTIONNAIRE)
                .build();
        OperationalLinksDto link41 = OperationalLinksDto.builder()
                .targetVariableId(41)
                .targetVariableLabel("VAR41")
                .targetSystem(TYPE_SYSTEM_GFR)
                .build();
        RDMVariableDto.RDMVariableDtoBuilder varANIMATION1 = RDMVariableDto.builder();
        RDMVariableDto.RDMVariableDtoBuilder varANIMATION2 = RDMVariableDto.builder();
        RDMVariableDto.RDMVariableDtoBuilder varANIMATION3 = RDMVariableDto.builder();
        RDMVariableDto.RDMVariableDtoBuilder varANIMATION4 = RDMVariableDto.builder();

        varANIMATION1.id(1).idVariable(1);
        varANIMATION2.id(2).idVariable(2);
        varANIMATION3.id(3).idVariable(3);
        varANIMATION4.id(4).idVariable(4);
        varANIMATION1.operationalLinks(List.of(link11, link12));
        varANIMATION2.operationalLinks(List.of(link21));
        varANIMATION3.operationalLinks(List.of(link31));
        varANIMATION4.operationalLinks(List.of(link41));

        return List.of(varANIMATION1.build(), varANIMATION2.build(), varANIMATION3.build(), varANIMATION4.build());
    }

    private List<RDMVariableDto> getExpectedLinkedVariables() {

        RDMVariableDto.RDMVariableDtoBuilder linkedVariable1 = RDMVariableDto.builder();
        RDMVariableDto.RDMVariableDtoBuilder linkedVariable2 = RDMVariableDto.builder();
        RDMVariableDto.RDMVariableDtoBuilder linkedVariable3 = RDMVariableDto.builder();

        linkedVariable1.idVariable(1);
        linkedVariable1.targetVariableId(11);
        linkedVariable1.targetSystem(TYPE_SYSTEM_GFR);
        linkedVariable1.targetLabel("VAR11");

        linkedVariable2.idVariable(2);
        linkedVariable2.targetVariableId(21);
        linkedVariable2.targetSystem(TYPE_SYSTEM_GFR);
        linkedVariable2.targetLabel("VAR21");

        linkedVariable3.idVariable(4);
        linkedVariable3.targetVariableId(41);
        linkedVariable3.targetSystem(TYPE_SYSTEM_GFR);
        linkedVariable3.targetLabel("VAR41");

        return List.of(linkedVariable1.build(), linkedVariable2.build(), linkedVariable3.build());
    }
}