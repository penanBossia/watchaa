package fr.mediametrie.panel.transverse.pivotpanel;

import fr.mediametrie.panel.transverse.pivotpanel.common.chain.ChainBuilder;
import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Chainable;
import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.CSVFileDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;

import static fr.mediametrie.panel.transverse.pivotpanel.common.dto.Constants.*;

import java.util.List;
import java.util.Map;

public class TestUtils {

    public static <T> Chainable<T> chainBuilder(final List<Handler<T>> handlerList) {
        final ChainBuilder<T> builder = ChainBuilder.chainBuilder();
        final ChainBuilder<T>.SuccessorBuilder successorBuilder = builder.first(handlerList.getFirst());
        for (int i = 1; i < handlerList.size(); i++) {
            successorBuilder.next(handlerList.get(i));
        }
        return successorBuilder.build();
    }

    private static Map<String, RDMVariableDto> initRdmVariables() {
        return Map.of(
                "test", RDMVariableDto.builder()
                        .sourceLabel("test")
                        .targetSystem(TYPE_SYSTEM_GFR)
                        .sourceEntityType(ENTITY_FOYER)
                                .targetEntityType(ENTITY_FOYER)
                        .targetLabel("varGFR1").build(),
                "toto", RDMVariableDto.builder()
                        .sourceLabel("toto")
                        .targetSystem(TYPE_SYSTEM_GFR)
                        .sourceEntityType(ENTITY_INDIVIDU)
                                .targetEntityType(ENTITY_INDIVIDU)
                        .targetLabel("varGFR2").build(),
                "tata", RDMVariableDto.builder()
                        .sourceLabel("tata")
                        .targetSystem(TYPE_SYSTEM_ANIMATION)
                        .sourceEntityType(ENTITY_FOYER)
                        .targetEntityType("table1")
                        .targetLabel("varSF1").build(),
                "titi", RDMVariableDto.builder()
                        .sourceLabel("titi")
                        .targetSystem(TYPE_SYSTEM_ANIMATION)
                        .sourceEntityType(ENTITY_INDIVIDU)
                        .targetEntityType("table2")
                        .targetLabel("varSF2").build(),
                "var", RDMVariableDto.builder()
                        .sourceLabel("var")
                        .targetSystem(TYPE_SYSTEM_GFR)
                        .sourceEntityType(ENTITY_INDIVIDU)
                        .targetEntityType(ENTITY_INDIVIDU)
                        .targetLabel("varGFR3").build(),
                "tar", RDMVariableDto.builder()
                        .sourceLabel("tar")
                        .targetSystem(TYPE_SYSTEM_ANIMATION)
                        .sourceEntityType(ENTITY_INDIVIDU)
                        .targetEntityType("table3")
                        .targetLabel("varSF3").build(),
                "varREP", RDMVariableDto.builder()
                        .sourceLabel("varREP")
                        .targetSystem(TYPE_SYSTEM_GFR)
                        .sourceEntityType(ENTITY_INDIVIDU)
                        .targetEntityType(ENTITY_INDIVIDU)
                        .targetLabel("varGFR4").build(),
                "varPDR", RDMVariableDto.builder()
                        .sourceLabel("varPDR")
                        .targetSystem(TYPE_SYSTEM_ANIMATION)
                        .sourceEntityType(ENTITY_INDIVIDU)
                        .targetEntityType("table4")
                        .targetLabel("varSF4").build()
        );

    }

    public static TranslationContext buildTranslationContext(String[] headers, List<String[]> rows, String source ) {
        TranslationContext context = new TranslationContext();
        CSVFileDto csvFileDto = new CSVFileDto(headers, rows);
        context.setCsvFileDto(csvFileDto);
        context.setSource(source);
        context.setVariableMap(initRdmVariables());
        return context;
    }

    public static TranslationContext buildTranslationContext(String source, Map<String, Map<String, String>> dataMap) {
        TranslationContext context = new TranslationContext();
        context.setSource(source);
        context.setDataMap(dataMap);
        context.setVariableMap(initRdmVariables());
        return context;
    }


}
