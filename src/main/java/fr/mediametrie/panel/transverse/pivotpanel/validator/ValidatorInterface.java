package fr.mediametrie.panel.transverse.pivotpanel.validator;

import java.util.List;
import java.util.Set;

public interface ValidatorInterface {

    List<String> control(List<String> variables, Set<String> rdmVariables);
}
