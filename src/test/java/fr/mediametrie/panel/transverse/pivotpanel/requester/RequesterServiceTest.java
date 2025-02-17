package fr.mediametrie.panel.transverse.pivotpanel.requester;

import com.fasterxml.jackson.databind.ObjectMapper;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.SourceDto;
import fr.mediametrie.panel.transverse.pivotpanel.requester.internal.RequesterService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static fr.mediametrie.panel.transverse.pivotpanel.common.ModuleConstants.GPAN;
import static fr.mediametrie.panel.transverse.pivotpanel.common.ModuleConstants.SALESFORCE;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class RequesterServiceTest {

    @Mock
    private ObjectMapper objectMapper;

    @Mock
    private ResourceLoader resourceLoader;

    @InjectMocks
    private RequesterService requesterService;

    @Test
    void testGetDataDictionaryBySource() throws IOException {
        String source = "CATI1";
        Resource resource = mock(Resource.class);
        String jsonContent = "[{\"name\":\"VAR1\",\"sources\":[{\"libelleSource\":\"CATI\"}]},{\"name\":\"VAR2\",\"sources\":[{\"libelleSource\":\"OTHER\"}]}]";
        RDMVariableDto[] rdmVariableDtos = {
                RDMVariableDto.builder().id(1).shortLabel("VAR1").source(SourceDto.builder().labelVOXCO("VAR1")
                                .files(List.of("CATI1")).isMandatory(true).build()).destination(GPAN).build(),
                RDMVariableDto.builder().id(2).shortLabel("VAR2").source(SourceDto.builder().labelVOXCO("VAR2")
                        .files(List.of("CATI1")).isMandatory(true).build()).destination(SALESFORCE).build()
        };

        when(resourceLoader.getResource("classpath:rdm/rdm-mock.json")).thenReturn(resource);
        when(resource.getContentAsString(StandardCharsets.UTF_8)).thenReturn(jsonContent);
        when(objectMapper.readValue(jsonContent, RDMVariableDto[].class)).thenReturn(rdmVariableDtos);

        List<RDMVariableDto> result = requesterService.getDataDictionaryBySource(source);

        assertThat(result).hasSize(2);
        assertThat(result.getFirst().getSource().getLabelVOXCO()).isEqualTo("VAR1");
    }

    @Test
    void testGetDataDictionaryBySource_IOException() throws IOException {
        String source = "CATI1";
        Resource resource = mock(Resource.class);

        when(resourceLoader.getResource("classpath:rdm/rdm-mock.json")).thenReturn(resource);
        when(resource.getContentAsString(StandardCharsets.UTF_8)).thenThrow(new IOException());

        assertThrows(RuntimeException.class, () -> requesterService.getDataDictionaryBySource(source));
    }
}
