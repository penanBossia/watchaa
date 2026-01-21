package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service.steps.systemtranslation;

import com.fasterxml.jackson.core.type.TypeReference;
import fr.mediametrie.panel.transverse.pivotpanel.TestUtils;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.DictionaryKey;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.TypeSystem;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.SystemTranslationContext;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class PivotsTranslationStepTest {
    PivotsTranslationStep step = new PivotsTranslationStep();

    /**
     *
     * @return les arguments pour les tests de translation des pivots
     * cas 1 : deux variables du même objets SF sont dispatchés sur des objets différents dans GFR
     * cas 2 : deux variables de deux objets SF sont dispatchés sur le même objet dans GFR
     */
    public static Stream<Arguments> createTestParams() {
        return Stream.of(
                Arguments.of("pivots_to_translate.json", "pivots_translated.json"),
                Arguments.of("pivots_to_translate_2.json", "pivots_translated_2.json")
                );
    }

    @ParameterizedTest
    @MethodSource("createTestParams")
    void itShouldTranslatePivots(String inputFile, String outputFile) throws Exception {
        // given
        String sourceSystem = TypeSystem.ANIMATION.name();
        RDMVariableDto var1 = RDMVariableDto.builder().sourceLabel("varSF1").sourceEntityType("table1").targetEntityType("foyer").targetLabel("varGPAN1").build();
        RDMVariableDto var2 = RDMVariableDto.builder().sourceLabel("varSF2").sourceEntityType("table2").targetEntityType("individu").targetLabel("varGPAN2").build();
        RDMVariableDto var3 = RDMVariableDto.builder().sourceLabel("varSF3").sourceEntityType("table1").targetEntityType("equipement").targetLabel("varGPAN3").build();
        RDMVariableDto var4 = RDMVariableDto.builder().sourceLabel("varSF4").sourceEntityType("table3").targetEntityType("individu").targetLabel("varGPAN4").build();

        Map<DictionaryKey, RDMVariableDto> dictionaryMap = new HashMap<>();
        dictionaryMap.put(new DictionaryKey("varSF1", "table1", sourceSystem), var1);
        dictionaryMap.put(new DictionaryKey("varSF2", "table2", sourceSystem), var2);
        dictionaryMap.put(new DictionaryKey("varSF3", "table1", sourceSystem), var3);
        dictionaryMap.put(new DictionaryKey("varSF4", "table3", sourceSystem), var4);

        String inputResourcePath = "json_objects/" + inputFile;
        String outputResourcePath = "json_objects/" + outputFile;
        List<PivotDto> actual =
                TestUtils.readObjectFromFile(inputResourcePath, new TypeReference<>() {});

        SystemTranslationContext context = new SystemTranslationContext();
        context.setSourceSystem(TypeSystem.ANIMATION);
        context.setTargetSystem(TypeSystem.GFR);
        context.setDictionnaryMap(dictionaryMap);
        context.setSourcePivots(actual);
        List<PivotDto> expectedPivotsList =
                TestUtils.readObjectFromFile(outputResourcePath, new TypeReference<>() {});

        // when
        boolean halt = step.process(context);

        // then
        assertFalse(halt);
        List<PivotDto> actualPivotsList = context.getTargetPivots();
        assertEquals(expectedPivotsList.size(), actualPivotsList.size());
        for (int i = 0; i < expectedPivotsList.size(); i++) {
            assertEquals(expectedPivotsList.get(i).getIdFoyer(), actualPivotsList.get(i).getIdFoyer());
            assertEquals(expectedPivotsList.get(i).getIdFoyerSF(), actualPivotsList.get(i).getIdFoyerSF());
            // vérification de l'ordre des objets
            List<PivotDto.PivotObject> expectedObjects = expectedPivotsList.get(i).getObjects();
            List<PivotDto.PivotObject> actualObjects = actualPivotsList.get(i).getObjects();
            for (int j = 0; j < expectedObjects.size(); j++) {
                assertEquals(expectedObjects.get(j), actualObjects.get(j));
            }
        }
    }
}