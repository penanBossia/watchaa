package fr.mediametrie.panel.transverse.pivotpanel;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import fr.mediametrie.panel.transverse.pivotpanel.common.chain.ChainBuilder;
import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Chainable;
import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.CSVFileDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ControlDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.DictionaryKey;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;
import org.jeasy.rules.api.Facts;

import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.*;
import static fr.mediametrie.panel.transverse.pivotpanel.validator.internal.validation.ValidationRulesBuilder.*;
import static fr.mediametrie.panel.transverse.pivotpanel.validator.internal.validation.ValidationRulesBuilder.CONTROLES;

import java.io.InputStream;
import java.util.*;

public class TestUtils {

    public static <T> Chainable<T> chainBuilder(final List<Handler<T>> handlerList) {
        final ChainBuilder<T> builder = ChainBuilder.chainBuilder();
        final ChainBuilder<T>.SuccessorBuilder successorBuilder = builder.first(handlerList.getFirst());
        for (int i = 1; i < handlerList.size(); i++) {
            successorBuilder.next(handlerList.get(i));
        }
        return successorBuilder.build();
    }

    private static Map<DictionaryKey, RDMVariableDto> initRdmVariables(String source) {
        Map<DictionaryKey, RDMVariableDto> map = new HashMap<>();

        RDMVariableDto var1 = RDMVariableDto.builder()
                .sourceLabel("test")
                .targetSystem(TYPE_SYSTEM_GFR)
                .sourceEntityType(ENTITY_FOYER)
                .targetEntityType(ENTITY_FOYER)
                .targetLabel("varGFR1").build();
        map.put(new DictionaryKey("test", ENTITY_FOYER, source), var1);

        RDMVariableDto var2 = RDMVariableDto.builder()
                .sourceLabel("toto")
                .targetSystem(TYPE_SYSTEM_GFR)
                .sourceEntityType(ENTITY_INDIVIDU)
                .targetEntityType(ENTITY_INDIVIDU)
                .targetLabel("varGFR2").build();
        map.put(new DictionaryKey("toto", ENTITY_INDIVIDU, source), var2);

        RDMVariableDto var3 = RDMVariableDto.builder()
                .sourceLabel("tata")
                .targetSystem(TYPE_SYSTEM_ANIMATION)
                .sourceEntityType(ENTITY_FOYER)
                .targetEntityType("table1")
                .targetLabel("varSF1").build();
        map.put(new DictionaryKey("tata", ENTITY_FOYER, source), var3);

        RDMVariableDto var4 = RDMVariableDto.builder()
                .sourceLabel("titi")
                .targetSystem(TYPE_SYSTEM_ANIMATION)
                .sourceEntityType(ENTITY_INDIVIDU)
                .targetEntityType("table2")
                .targetLabel("varSF2").build();
        map.put(new DictionaryKey("titi", ENTITY_INDIVIDU, source), var4);

        RDMVariableDto var5 = RDMVariableDto.builder()
                .sourceLabel("var")
                .targetSystem(TYPE_SYSTEM_GFR)
                .sourceEntityType(ENTITY_FOYER)
                .targetEntityType(ENTITY_FOYER)
                .targetLabel("varGFR3").build();
        map.put(new DictionaryKey("var", ENTITY_FOYER, source), var5);

        RDMVariableDto var6 = RDMVariableDto.builder()
                .sourceLabel("tar")
                .targetSystem(TYPE_SYSTEM_ANIMATION)
                .sourceEntityType(ENTITY_INDIVIDU)
                .targetEntityType("table3")
                .targetLabel("varSF3").build();
        map.put(new DictionaryKey("tar", ENTITY_INDIVIDU, source), var6);

        RDMVariableDto var7 = RDMVariableDto.builder()
                .sourceLabel("xar")
                .targetSystem(TYPE_SYSTEM_ANIMATION)
                .sourceEntityType(ENTITY_INDIVIDU)
                .targetEntityType("table3")
                .targetLabel("xarSF4").build();
        map.put(new DictionaryKey("xar", ENTITY_INDIVIDU, source), var7);

        return map;
    }

    public static TranslationContext buildTranslationContext(String[] headers, List<String[]> rows, String source ) {
        TranslationContext context = new TranslationContext();
        CSVFileDto csvFileDto = new CSVFileDto(headers, rows);
        context.setCsvFileDto(csvFileDto);
        context.setSource(source);
        context.setRdmDictionnaryMap(initRdmVariables(source));
        Map<String, Map<String, String>> dataMap = new HashMap<>();
        for (String[] row : rows) {
            Map<String, String> rowToMap = new HashMap<>();
            String rowId = row[0];
            for (int j = 0; j < row.length; j++) {
                rowToMap.put(headers[j], row[j]);
            }
            dataMap.put(rowId, rowToMap);
        }
        context.setDataMap(dataMap);
        return context;
    }

    public static <T> T readObjectFromFile(String resourcePath, TypeReference<T> typeReference) throws Exception {
        try (InputStream inputStream = Thread.currentThread()
                .getContextClassLoader()
                .getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                throw new IllegalArgumentException("Resource not found: " + resourcePath);
            }
            return new ObjectMapper().readValue(inputStream, typeReference);
        }
    }

    public static Facts createFacts(String source, String[] headers, Set<String> rdmVariables) {
        Facts facts = new Facts();
        List<String[]> rows = new ArrayList<>();
        rows.add(new String[]{"1", "1"});
        facts.put(SOURCE, source);
        facts.put(CSV_FILE, new CSVFileDto(headers, rows));
        facts.put(RDM_VARIABLES, rdmVariables);
        facts.put(CONTROLES, new ArrayList<ControlDto>());
        return facts;
    }
}
