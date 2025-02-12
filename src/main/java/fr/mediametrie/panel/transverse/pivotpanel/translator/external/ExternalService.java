package fr.mediametrie.panel.transverse.pivotpanel.translator.external;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.CSVFile;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.Controle;
import fr.mediametrie.panel.transverse.pivotpanel.requester.RequesterInterface;
import fr.mediametrie.panel.transverse.pivotpanel.requester.external.dto.RDMVariable;
import fr.mediametrie.panel.transverse.pivotpanel.validator.ValidatorInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@RequiredArgsConstructor
@Service
public class ExternalService implements ExternalInterface {

    private final RequesterInterface requester;
    private final ValidatorInterface validator;

    @Override
    public List<RDMVariable> getDataDictionaryBySource(String source) {
            return requester.getDataDictionaryBySource(source);
    }

    @Override
    public List<Controle> validate(CSVFile file, Set<String> rdmVariables) {
        return validator.validate(file, rdmVariables);
    }
}
