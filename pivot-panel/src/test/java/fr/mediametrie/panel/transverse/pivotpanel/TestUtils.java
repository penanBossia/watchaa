package fr.mediametrie.panel.transverse.pivotpanel;

import fr.mediametrie.panel.transverse.pivotpanel.common.chain.ChainBuilder;
import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Chainable;
import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.CSVFileDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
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
                "xar", RDMVariableDto.builder()
                        .sourceLabel("xar")
                        .targetSystem(TYPE_SYSTEM_ANIMATION)
                        .sourceEntityType(ENTITY_INDIVIDU)
                        .targetEntityType("table4")
                        .targetLabel("xarSF4").build()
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

    public static PivotDto buildPivot() {
        PivotDto pivotDto = new PivotDto();
        pivotDto.setIdFoyer("id");
        pivotDto.setIdFoyerSF("idSF");
        pivotDto.setIdFoyerPanelisteSF("idPSF");
        pivotDto.setTypePanel("MMT");

        PivotDto.PivotIndividuDto individuDto1 = new PivotDto.PivotIndividuDto();
        individuDto1.setIdIndividuSF("idISF1");
        individuDto1.setIdIndividuPanelisteSF("idIPSF1");
        individuDto1.setPaneliste(true);

        PivotDto.PivotIndividuDto individuDto2 = new PivotDto.PivotIndividuDto();
        individuDto2.setIdIndividuSF("idISF2");
        individuDto2.setIdIndividuPanelisteSF("idIPSF2");
        individuDto2.setPaneliste(false);
        PivotDto.PivotEquipementDto equipementDto = new PivotDto.PivotEquipementDto();
        equipementDto.setId("idE");


        // variables foyer
        PivotDto.Variable varFoyer1 = new PivotDto.Variable("fieldF1", "valueF1", "tableF1", "destinationF1");
        PivotDto.Variable varFoyer2 = new PivotDto.Variable("fieldF2", "valueF2", "tableF2", "destinationF2");
        // variables individus
        PivotDto.Variable varInd11 = new PivotDto.Variable("fieldI11", "valueI11", "tableI11", "destinationI11");
        PivotDto.Variable varInd12 = new PivotDto.Variable("fieldI12", "valueI12", "tableI12", "destinationI12");
        PivotDto.Variable varInd13 = new PivotDto.Variable("fieldI13", "valueI13", "tableI13", "destinationI13");
        PivotDto.Variable varInd21 = new PivotDto.Variable("fieldI21", "valueI21", "tableI21", "destinationI21");
        PivotDto.Variable varInd22 = new PivotDto.Variable("fieldI22", "valueI22", "tableI22", "destinationI22");
        // variables equipement
        PivotDto.Variable varEquipment = new PivotDto.Variable("fieldE1", "valueE1", "tableE1", "destinationE1");

        individuDto1.setVariables(List.of(varInd11, varInd12, varInd13));
        individuDto2.setVariables(List.of(varInd21, varInd22));
        equipementDto.setVariables(List.of(varEquipment));
        pivotDto.setVariables(List.of(varFoyer1, varFoyer2));
        pivotDto.setIndividus(List.of(individuDto1, individuDto2));
        pivotDto.setEquipements(List.of(equipementDto));
        return pivotDto;
    }


}
