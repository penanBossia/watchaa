package fr.mediametrie.panel.transverse.pivotpanel;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;

public class ModularityTest {

    @Test
    void shouldBeCompliant() {
        ApplicationModules.of(PivotPanelApplication.class).verify();
    }

    @Test
    void writeDocumentationSnippets() {

        new Documenter(ApplicationModules.of(PivotPanelApplication.class))
                .writeModulesAsPlantUml()
                .writeIndividualModulesAsPlantUml();
    }
}