package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.SourceDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.port.RequesterInterface;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static fr.mediametrie.panel.transverse.pivotpanel.common.ModuleConstants.GPAN;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class FetchDataDictionaryStepTest {

    @InjectMocks
    private FetchDataDictionaryStep fetchDataDictionaryStep;

    @Mock
    private RequesterInterface requesterInterface;

    @Test
    void itShouldFetchDictionaryData() {
        TranslationContext context = new TranslationContext();
        context.setSource("CATI");

        List<RDMVariableDto> dataDictionaries = List.of(
                RDMVariableDto.builder().id(1).source(SourceDto.builder().labelVOXCO("VAR1").build()).destination(GPAN).build()
        );
        when(requesterInterface.getDataDictionaryBySource("CATI")).thenReturn(dataDictionaries);

        boolean result = fetchDataDictionaryStep.process(context);

        assertFalse(result);
        assertEquals(1, context.getVariableMap().size());
    }
}
