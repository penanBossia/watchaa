package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.formstranslation;

import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.StepUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.*;

import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.FILE_LABEL_CATI;

@Component
@Order(40)
@Slf4j
public class BuildCATIPivotStep implements Handler<TranslationContext> {

    @Override
    public boolean process(TranslationContext request) {

        if (!FILE_LABEL_CATI.equals(request.getSource())) {
            return false;
        }
        Map<String, RDMVariableDto> rdmDictionnaryMap = request.getRdmDictionnaryMap();
        Map<String, Map<String, String>> dataMap = request.getDataMap();
        dataMap.keySet().forEach(idFoyer -> {
            Map<String, String> foyerData = dataMap.get(idFoyer);
            PivotDto pivotDto = buildCATIPivot(idFoyer, foyerData, rdmDictionnaryMap);
            request.getPivotDtoList().add(pivotDto);
        });
        return dataMap.isEmpty();
    }

    /**
     *
     * @param idFoyer l'identifiant du foyer
     * @param dataMap la map contenant les valeurs des variables du CSV pour le foyer
     * @param rdmDictionnaryMap le dictionnaire RDM
     * @return le pivot contenant les objets et les variables pour le foyer
     * 1. Les variables sont groupées par table (la table correspondant au typeEntity du RDMVariableDto)
     * 2. Pour les variables non indexées seront dans une map : (table -> PivotObject)
     * 3. Pour les variables indexées seront dans une map : (table -> (index -> PivotObject))
     * 4. Les values des deux map (des PivotObject) constituent les variables objets du pivot
     * N.B : l'utilisation de la LinkedhasMap permet de garder l'ordre de traitement des variables dans le pivot
     */
    private PivotDto buildCATIPivot(String idFoyer, Map<String, String> dataMap,
                                    Map<String, RDMVariableDto> rdmDictionnaryMap) {

        PivotDto pivotDto = new PivotDto();
        pivotDto.setIdFoyer(idFoyer);
        // La map des objets non indexés (en l'occurrence ceux contenant les variables foyer) : table -> (index -> PivotObject)
        Map<String, PivotDto.PivotObject> nonIndexedObjectsByTable = new LinkedHashMap<>();
        // La map des objets indexés (en l'occurrence ceux contenant les variables individus) : table -> (index -> PivotObject)
        Map<String, Map<Integer, PivotDto.PivotObject>> indexedObjectsByTable = new LinkedHashMap<>();
        for (Map.Entry<String, String> entry : dataMap.entrySet()) {
            String columnName = entry.getKey();
            String value = entry.getValue();
            String variableName = StepUtils.extractRdmVariableName(columnName);
            RDMVariableDto rdmVariableDto = rdmDictionnaryMap.get(variableName);
            if (rdmVariableDto == null) {
                continue;
            }
            Integer index = StepUtils.extractVariableIndex(columnName, dataMap);
            String table = rdmVariableDto.getTargetEntityType();
            if (index == null) {
                addVariableToNonIndexedObjectsMap(nonIndexedObjectsByTable, table, rdmVariableDto, value);
            } else {
                addVariableToIndexedObjectsMap(indexedObjectsByTable, table, index, rdmVariableDto, value);
            }
        }
        fillPivot(pivotDto, nonIndexedObjectsByTable, indexedObjectsByTable);
        return pivotDto;
    }

    /**
     *
     * @param pivotDto le pivot à remplir
     * @param nonIndexedObjectsByTable la map des objets non indexés
     * @param indexedObjectsByTable la map des objets indexés
     * 1. boucle sur les objets non indexés pour les rajouter au pivot
     * 2. boucle sur les objets indexés pour les rajouter au pivot dans l'ordre de leur index
     */
    private static void fillPivot(PivotDto pivotDto, Map<String, PivotDto.PivotObject> nonIndexedObjectsByTable,
                                  Map<String, Map<Integer, PivotDto.PivotObject>> indexedObjectsByTable) {

        pivotDto.getObjects().addAll(nonIndexedObjectsByTable.values());
        for (Map.Entry<String, Map<Integer, PivotDto.PivotObject>> e : indexedObjectsByTable.entrySet()) {
            Collection<PivotDto.PivotObject> objectsSortedByIndex = e.getValue().values();
            objectsSortedByIndex.stream()
                    .filter(o -> !o.getVariables().isEmpty())
                    .forEach(pivotDto.getObjects()::add);
        }
    }

    /**
     *
     * @param nonIndexedObjectsByTable la map des objets non indexés
     * @param table la table sur laquelle sera rajoutée la variable
     * @param rdmVariableDto la variable RDM associée à la variable
     * @param value la valeur de la variable dans le CSV
     * 1. Ajoute l'entrée pour la table si elle n'existe pas dans la map
     * 2. Ajoute la variable à la liste des variables associées à la table
     */
    private void addVariableToNonIndexedObjectsMap(Map<String, PivotDto.PivotObject> nonIndexedObjectsByTable,
                                                   String table, RDMVariableDto rdmVariableDto, String value) {
        PivotDto.PivotObject obj = nonIndexedObjectsByTable.computeIfAbsent(table,
                t -> new PivotDto.PivotObject(null, t, new ArrayList<>()));
        StepUtils.addVariable(obj, rdmVariableDto, value);
    }

    /**
     *
     * @param indexedObjectsByTable la map des objets indéxés
     * @param table la table sur laquelle sera rajoutée la variable
     * @param index l'index de l'objet sur lequel rajouter la variable
     * @param rdmVariableDto la variable RDM associée à la variable
     * @param value la valeur de la variable dans le CSV
     * 1. Ajoute l'entrée pour la table si elle n'existe pas dans la map
     * 2. Ajoute l'entrée pour l'index si elle n'existe pas dans la map
     * 3. Ajoute la variable à la liste des variables associées à la table indexée
     */
    private void addVariableToIndexedObjectsMap(Map<String, Map<Integer, PivotDto.PivotObject>> indexedObjectsByTable,
                                                String table, Integer index, RDMVariableDto rdmVariableDto, String value) {
        Map<Integer, PivotDto.PivotObject> objectsByIndexMap =
                indexedObjectsByTable.computeIfAbsent(table, t -> new TreeMap<>());
        PivotDto.PivotObject objectAtIndex = objectsByIndexMap.computeIfAbsent(index,
                i -> new PivotDto.PivotObject(null, table, new ArrayList<>()));
        StepUtils.addVariable(objectAtIndex, rdmVariableDto, value);
    }
}