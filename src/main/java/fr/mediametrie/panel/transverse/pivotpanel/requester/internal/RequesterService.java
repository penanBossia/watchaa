package fr.mediametrie.panel.transverse.pivotpanel.requester.internal;

import com.fasterxml.jackson.databind.ObjectMapper;
import fr.mediametrie.panel.transverse.pivotpanel.common.port.RequesterInterface;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RequesterService implements RequesterInterface {

    private final ObjectMapper objectMapper;
    private final ResourceLoader resourceLoader;

    @Override
    public List<RDMVariableDto> getDataDictionaryBySource(String source) {

        try {
            List<RDMVariableDto> rdmVariableDtos = Arrays.stream(objectMapper.readValue(resourceLoader.getResource("classpath:rdm/rdm-mock.json")
                    .getContentAsString(StandardCharsets.UTF_8), RDMVariableDto[].class)).toList();

            return rdmVariableDtos.stream()
                    .filter(rv -> rv.getSource().getFiles().contains(source))
                    .collect(Collectors.toList());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
