package fr.mediametrie.panel.transverse.pivotpanel.translator;

import fr.mediametrie.panel.transverse.pivotpanel.requester.external.dto.RDMVariable;
import fr.mediametrie.panel.transverse.pivotpanel.requester.external.dto.Source;
import fr.mediametrie.panel.transverse.pivotpanel.translator.external.ExternalInterface;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.FetchDataDictionaryStep;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class FetchDataDictionaryStepTest {

    @InjectMocks
    private FetchDataDictionaryStep fetchDataDictionaryStep;

    @Mock
    private ExternalInterface externalService;

    @Test
    void testProcess_ValidData() {
        TranslationContext context = new TranslationContext();
        context.setSource("CATI");

        List<RDMVariable> dataDictionaries = List.of(
                RDMVariable.builder().id(1).source(Source.builder().libelleVoxco("VAR1").build()).destination("GPAN").build()
        );
        when(externalService.getDataDictionaryBySource("CATI")).thenReturn(dataDictionaries);

        boolean result = fetchDataDictionaryStep.process(context);

        assertTrue(result);
        assertEquals(1, context.getVariableMap().size());
    }
}
