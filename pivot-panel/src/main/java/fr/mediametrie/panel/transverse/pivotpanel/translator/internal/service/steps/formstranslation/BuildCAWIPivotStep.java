package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.formstranslation;

import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.StepUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.FILE_LABEL_CAWI;

@Component
@Order(50)
public class BuildCAWIPivotStep implements Handler<TranslationContext> {

    @Override
    public boolean process(TranslationContext request) {

        if (!StringUtils.equals(request.getSource(), FILE_LABEL_CAWI)) {
            return false;
        }
        Map<String, RDMVariableDto> rdmDictionnaryMap = request.getRdmDictionnaryMap();
        Map<String, Map<String, String>> dataMap = request.getDataMap();
        dataMap.keySet().forEach(idIndividualSF -> {
            Map<String, String> individualData = dataMap.get(idIndividualSF);
            PivotDto pivotDto = buildCAWIPivot(idIndividualSF, individualData, rdmDictionnaryMap);
            request.getPivotDtoList().add(pivotDto);
        });
        return dataMap.isEmpty();
    }

    /**
     *
     * @param idIndividualSF l'identifiant du foyer
     * @param dataMap la map contenant les valeurs des variables du CSV pour le foyer
     * @param rdmDictionnaryMap le dictionnaire RDM
     * @return le pivot contenant les objets et les variables pour le foyer
     * 1. Les variables sont groupées par table (la table correspondant au typeEntity du RDMVariableDto)
     * 2. Pour les variables non indexées seront dans une map : (table -> PivotObject)
     */
    private PivotDto buildCAWIPivot(String idIndividualSF, Map<String, String> dataMap,
                                    Map<String, RDMVariableDto> rdmDictionnaryMap) {

        PivotDto pivotDto = new PivotDto();
        // La map des objets non indexés (en l'occurrence ceux contenant les variables foyer) : table -> (index -> PivotObject)
        Map<String, PivotDto.PivotObject> nonIndexedObjectsByTable = new LinkedHashMap<>();
        for (Map.Entry<String, String> entry : dataMap.entrySet()) {
            String columnName = entry.getKey();
            String value = entry.getValue();
            String variableName = StepUtils.extractRdmVariableName(columnName);
            RDMVariableDto rdmVariableDto = rdmDictionnaryMap.get(variableName);
            if (rdmVariableDto == null) {
                continue;
            }
            String table = rdmVariableDto.getTargetEntityType();
            addVariableToObjectsMap(idIndividualSF, nonIndexedObjectsByTable, table, rdmVariableDto, value);
        }
        pivotDto.getObjects().addAll(nonIndexedObjectsByTable.values());
        return pivotDto;
    }

    /**
     *
     * @param id l'id de l'individu
     * @param objectsByTable la map des objets non indexés
     * @param table la table sur laquelle sera rajoutée la variable
     * @param rdmVariableDto la variable RDM associée à la variable
     * @param value la valeur de la variable dans le CSV
     * 1. Ajoute l'entrée pour la table si elle n'existe pas dans la map
     * 2. Ajoute la variable à la liste des variables associées à la table
     */
    private void addVariableToObjectsMap(String id, Map<String, PivotDto.PivotObject> objectsByTable,
                                         String table, RDMVariableDto rdmVariableDto, String value) {
        PivotDto.PivotObject obj = objectsByTable.computeIfAbsent(table,
                tab -> new PivotDto.PivotObject(id, tab, new ArrayList<>()));
        StepUtils.addVariable(obj, rdmVariableDto, value);
    }
}
