package fr.mediametrie.panel.transverse.pivotpanel.validator.internal.validation.rules;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.CSVFileDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ControlDto;
import fr.mediametrie.panel.transverse.pivotpanel.validator.internal.model.ValidationRule;
import fr.mediametrie.panel.transverse.pivotpanel.validator.internal.validation.ValidationRulesBuilder;
import lombok.extern.slf4j.Slf4j;
import org.jeasy.rules.annotation.Action;
import org.jeasy.rules.annotation.Condition;
import org.jeasy.rules.annotation.Rule;
import org.jeasy.rules.api.Facts;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.FILE_LABEL_CATI;
import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.ControlType.FILE;
import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.ControlLevel.ERROR;
import static fr.mediametrie.panel.transverse.pivotpanel.validator.internal.validation.ValidationRulesBuilder.*;

@Slf4j
@Rule(priority = 0, name = "IDPaneliste Rule", description = "Vérification de la colonne IDPANELISTE")
@Component
public class IdPanelisteRule extends ValidationRule {


    @Override
    @Condition
    public boolean when(Facts facts) {
        String source = facts.get(SOURCE);
        CSVFileDto file = facts.get(CSV_FILE);
        return FILE_LABEL_CATI.equals(source) && !Arrays.asList(file.headers()).contains(ID_PANELISTE);
    }

    @Override
    @Action
    public void then(Facts facts) {
        List<ControlDto> controlDtos = facts.get(CONTROLES);
        String message = "La variable IDPANELISTE n'existe pas dans le CSV";
        ControlDto controlDto = createControl(FILE, ERROR, message, ValidationRulesBuilder.ID_PANELISTE);
        controlDtos.add(controlDto);
        facts.put(CONTROLES, controlDtos);
    }
}
