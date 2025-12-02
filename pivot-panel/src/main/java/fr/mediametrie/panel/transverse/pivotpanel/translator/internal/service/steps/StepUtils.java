package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RecodeType;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.recode.Recode;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.recode.RecodeFactory;
import lombok.experimental.UtilityClass;

import java.util.Map;
import java.util.Objects;
import java.util.regex.Matcher;

import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.*;

@UtilityClass
public class StepUtils {

    /**
     *
     * @param pivotObject l'objetPivot dans lequel ajouter la variable
     * @param cfg la configration de la variable fournie par le RDM
     * @param value la valeur de la variable fournie par le CSV
     * 1. Recoder la valeur
     * 2. Ajout de la variable dans la liste des variables de l'objetPivot
     */
    public static void addVariable(PivotDto.PivotObject pivotObject, RDMVariableDto cfg, String value) {
        String recodedValue = value;
        RecodeType recodeType = cfg.getRecodeType();
        if (recodeType != null) {
            Recode recode = RecodeFactory.getRecode(recodeType);
            recodedValue = recode.recode(value, cfg.getModalityDtoList());
        }
        pivotObject.getVariables().add(new PivotDto.Variable(cfg.getTargetLabel(), recodedValue, cfg.getTargetSystem()));
    }

    /**
     *
     * @param name le nom de la variable dans le CSV : exemple SEXE1, NB_TV, CSP42PDR
     * @return le nom de la variable dans le dictionnaire RDM : exemple SEXE, NB_TV, CSP42
     */
    public static String extractRdmVariableName(String name) {
        Matcher numberedMatcher = NUMBERED_VARIABLE_PATTERN.matcher(name);
        if (numberedMatcher.matches()) {
            return numberedMatcher.group(1);
        }
        Matcher pdrMatcher = PDR_VARIABLE_PATTERN.matcher(name);
        if (pdrMatcher.matches()) {
            return pdrMatcher.group(1);
        }
        Matcher repMatcher = REP_VARIABLE_PATTERN.matcher(name);
        if (repMatcher.matches()) {
            return repMatcher.group(1);
        }
        return name;
    }

    /**
     *
     * @param name le nom de la variable dans le CSV : exemple SEXE1, NB_TV, CSP42PDR
     * @param dataMap la map de données contenant les valeurs des variables du CSV
     * @return l'index de la variable : exemple 1 pour SEXE, null pour NB_TV, la valeur entière de la colonne PDR pour CSP42PDR
     */
    public static Integer extractVariableIndex(String name, Map<String, String> dataMap) {
        Matcher numberedMatcher = NUMBERED_VARIABLE_PATTERN.matcher(name);
        if (numberedMatcher.matches()) {
            return Integer.parseInt(numberedMatcher.group(2));
        }
        if (PDR_VARIABLE_PATTERN.matcher(name).matches()) {
            return Objects.nonNull(dataMap.get(PDR_COLUMN)) ? Integer.parseInt(dataMap.get(PDR_COLUMN)) : null;
        }
        if (REP_VARIABLE_PATTERN.matcher(name).matches()) {
            return Objects.nonNull(dataMap.get(REP_COLUMN)) ? Integer.parseInt(dataMap.get(REP_COLUMN)) : null;
        }
        return null;
    }
}
