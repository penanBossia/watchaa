package fr.mediametrie.panel.transverse.pivotpanel;

import fr.mediametrie.panel.transverse.pivotpanel.common.chain.ChainBuilder;
import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Chainable;
import fr.mediametrie.panel.transverse.pivotpanel.common.chain.Handler;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.CSVFileDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotPropertyDto;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.RDMVariableDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.internal.model.TranslationContext;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static fr.mediametrie.panel.transverse.pivotpanel.common.ModuleConstants.GPAN;
import static fr.mediametrie.panel.transverse.pivotpanel.common.ModuleConstants.SALESFORCE;

public class TestUtils {

    public static <T> Chainable<T> chainBuilder(final List<Handler<T>> handlerList) {
        final ChainBuilder<T> builder = ChainBuilder.chainBuilder();
        final ChainBuilder<T>.SuccessorBuilder successorBuilder = builder.first(handlerList.getFirst());
        for (int i = 1; i < handlerList.size(); i++) {
            successorBuilder.next(handlerList.get(i));
        }
        return successorBuilder.build();
    }

    public static TranslationContext buildTranslationContext(final boolean withPivot, final boolean withPivotChild,
                                                             final boolean withChildFilled) {
        TranslationContext context = new TranslationContext();
        List<String[]> rows = new ArrayList<>();
        rows.add(new String[]{"1", "2", "3", "02", "PARENT"});
        CSVFileDto csvFileDto = new CSVFileDto(new String[]{"IDPANELISTE", "VAR1", "VAR2", "SEXE1", "LIEN1"}, rows);
        context.setCsvFileDto(csvFileDto);
        context.setVariableMap(Map.of(
                "IDPANELISTE", RDMVariableDto.builder().build(),
                "VAR1", RDMVariableDto.builder().targetSystem(GPAN).build(),
                "VAR2", RDMVariableDto.builder().targetSystem(SALESFORCE).build(),
                "SEXE", RDMVariableDto.builder().targetSystem(GPAN).sourceEntityType("IND_NUM").build(),
                "LIEN", RDMVariableDto.builder().targetSystem(SALESFORCE).sourceEntityType("IND_NUM").build()
        ));

        if (withPivot) {
            final PivotDto pivotObject = createPivotObject(withPivotChild);
            if (withChildFilled) {
                fillPivotObject(pivotObject);
            }
            context.setPivotDtoList(List.of(pivotObject));

        } else {
            context.setPivotDtoList(new ArrayList<>());
        }
        return context;
    }

    public static PivotDto createPivotObject(boolean withPivotChild) {
        final PivotDto pivotDto = new PivotDto();
        pivotDto.setId("1");
        final Map<String, PivotPropertyDto> propertiesMap = new HashMap<>();
        final PivotPropertyDto property1 = new PivotPropertyDto("2", GPAN, null);
        final PivotPropertyDto property2 = new PivotPropertyDto("3", SALESFORCE, null);
        propertiesMap.put("VAR1", property1);
        propertiesMap.put("VAR2", property2);
        pivotDto.setProperties(propertiesMap);

        if (withPivotChild) {
            pivotDto.setChildren(List.of(new PivotDto("1")));
        } else {
            pivotDto.setChildren(new ArrayList<>());
        }
        return pivotDto;
    }

    public static void fillPivotObject(final PivotDto pivotToFill) {
        final PivotDto child = pivotToFill.getChildren().getFirst();
        final PivotPropertyDto property3 = new PivotPropertyDto("02", GPAN, "IND_NUM");
        final PivotPropertyDto property4 = new PivotPropertyDto("PARENT", SALESFORCE, "IND_NUM");
        final Map<String, PivotPropertyDto> childPropertiesMap = new HashMap<>();
        childPropertiesMap.put("SEXE", property3);
        childPropertiesMap.put("LIEN", property4);
        child.setProperties(childPropertiesMap);
    }
}
