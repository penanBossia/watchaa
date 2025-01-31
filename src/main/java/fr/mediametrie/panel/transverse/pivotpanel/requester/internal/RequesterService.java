package fr.mediametrie.panel.transverse.pivotpanel.requester.internal;

import com.fasterxml.jackson.databind.ObjectMapper;
import fr.mediametrie.panel.transverse.pivotpanel.requester.RequesterInterface;
import fr.mediametrie.panel.transverse.pivotpanel.requester.external.dto.RDMVariable;
import fr.mediametrie.panel.transverse.pivotpanel.requester.external.dto.Source;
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
    public List<RDMVariable> getDataDictionaryBySource(String source) {

        try {
            List<RDMVariable> rdmVariables = Arrays.stream(objectMapper.readValue(resourceLoader.getResource("classpath:rdm/rdm-mock.json")
                    .getContentAsString(StandardCharsets.UTF_8), RDMVariable[].class)).toList();

            return rdmVariables.stream()
                    .filter(rv -> rv.getSource().getFichier().contains(source))
                    .collect(Collectors.toList());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
