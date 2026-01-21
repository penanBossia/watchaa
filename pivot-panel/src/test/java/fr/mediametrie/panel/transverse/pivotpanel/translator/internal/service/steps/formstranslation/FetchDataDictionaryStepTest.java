package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.formstranslation;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.DictionaryKey;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.port.RequesterInterface;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class FetchDataDictionaryStepTest {

    @InjectMocks
    private FetchDataDictionaryStep fetchDataDictionaryStep;

    @Mock
    private RequesterInterface requesterInterface;

    @Test
    void itShouldFetchDictionaryData() {
        // given
        TranslationContext context = new TranslationContext();
        context.setSource("CATI");
        context.setVague("2021T1");

        List<RDMVariableDto> dataDictionaries = List.of(
                RDMVariableDto.builder().id(1).sourceLabel("VAR").sourceEntityType("FOYER").targetSystem(Constants.TYPE_SYSTEM_GFR).build()
        );
        when(requesterInterface.getDataDictionaryBySource(anyString(), anyString())).thenReturn(dataDictionaries);

        // when
        boolean result = fetchDataDictionaryStep.process(context);

        // then
        assertFalse(result);
        assertEquals(1, context.getRdmDictionnaryMap().size());
        DictionaryKey key = new DictionaryKey("VAR", "FOYER", "CATI");
        RDMVariableDto rdmVariableDto = context.getRdmDictionnaryMap().get(key);
        assertEquals(1, rdmVariableDto.getId());
        assertEquals(Constants.TYPE_SYSTEM_GFR, rdmVariableDto.getTargetSystem());
    }
}
