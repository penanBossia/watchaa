package fr.mediametrie.panel.transverse.pivotpanel.validator.internal;

import fr.mediametrie.panel.transverse.pivotpanel.validator.ValidatorInterface;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

@Slf4j
@Service
public class ValidatorService implements ValidatorInterface {
    @Override
    public List<String> control(List<String> variables, Set<String> rdmVariables) {

        List<String> warnings = new ArrayList<>();
        List<String> intersection = CollectionUtils.intersection(variables, rdmVariables).stream().toList();

        Collection<String> notExistsInRDM = CollectionUtils.disjunction(intersection, variables);
        Collection<String> notExistsInCSV = CollectionUtils.disjunction(intersection, rdmVariables);

        if(!notExistsInRDM.isEmpty()) {
            notExistsInRDM.stream().map(var -> "La variable " + var + " présente dans le CSV, n'existe pas dans RDM").forEach(warnings::add);
        }

        if(!notExistsInCSV.isEmpty()) {
            notExistsInCSV.stream().map(var -> "La variable " + var + " présente dans RDM, n'existe pas dans le CSV").forEach(warnings::add);
        }

        if (CollectionUtils.isNotEmpty(variables)) {
            warnings.forEach(log::warn);
        }

        return warnings;
    }
}
