package fr.mediametrie.panel.transverse.pivotpanel.validator.internal.validation.rules;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.CSVFileDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ControlDto;
import fr.mediametrie.panel.transverse.pivotpanel.validator.internal.model.ValidationRule;
import lombok.extern.slf4j.Slf4j;
import org.jeasy.rules.annotation.Action;
import org.jeasy.rules.annotation.Condition;
import org.jeasy.rules.annotation.Rule;
import org.jeasy.rules.api.Facts;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.TypeControl.FILE;
import static fr.mediametrie.panel.transverse.pivotpanel.validator.internal.validation.ValidationRulesBuilder.*;

@Slf4j
@Rule(priority = 0, name = "IDPaneliste Rule", description = "Vérification de la colonne IDPANELISTE")
@Component
public class IDPanelisteRule extends ValidationRule {

    public static final String ID_PANELISTE = "IDPANELISTE";

    @Override
    @Condition
    public boolean when(Facts facts) {
        CSVFileDto file = facts.get(CSV_FILE);
        return !Arrays.asList(file.headers()).contains(ID_PANELISTE);
    }

    @Override
    @Action
    public void then(Facts facts) {
        List<ControlDto> controlDtos = facts.get(CONTROLES);
        String message = "La variable IDPANELISTE n'existe pas dans le CSV";
        ControlDto controlDto = createControle(FILE, message, IDPANELISTE);
        controlDtos.add(controlDto);
        facts.put(CONTROLES, controlDtos);
    }
}
