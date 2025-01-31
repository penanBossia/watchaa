package fr.mediametrie.panel.transverse.pivotpanel.requester;

import com.fasterxml.jackson.databind.ObjectMapper;
import fr.mediametrie.panel.transverse.pivotpanel.requester.external.dto.RDMVariable;
import fr.mediametrie.panel.transverse.pivotpanel.requester.external.dto.Source;
import fr.mediametrie.panel.transverse.pivotpanel.requester.internal.RequesterService;
import org.junit.jupiter.api.BeforeEach;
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
        RDMVariable[] rdmVariables = {
                RDMVariable.builder().id(1).libelleCourt("VAR1").source(Source.builder().libelleVoxco("VAR1").fichier(List.of("CATI1")).obligatoire(true).build())
                        .destination("GPAN").build(),
                RDMVariable.builder().id(2).libelleCourt("VAR2").source(Source.builder().libelleVoxco("VAR2").fichier(List.of("CATI1")).obligatoire(true).build()).destination("SF").build()
        };

        when(resourceLoader.getResource("classpath:rdm/rdm-mock.json")).thenReturn(resource);
        when(resource.getContentAsString(StandardCharsets.UTF_8)).thenReturn(jsonContent);
        when(objectMapper.readValue(jsonContent, RDMVariable[].class)).thenReturn(rdmVariables);

        List<RDMVariable> result = requesterService.getDataDictionaryBySource(source);

        assertThat(result).hasSize(2);
        assertThat(result.getFirst().getSource().getLibelleVoxco()).isEqualTo("VAR1");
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
