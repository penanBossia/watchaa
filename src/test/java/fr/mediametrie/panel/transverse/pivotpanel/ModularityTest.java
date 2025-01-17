package fr.mediametrie.panel.transverse.pivotpanel;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

public class ModularityTest {

    @Test
    void shouldBeCompliant() {
        ApplicationModules.of(PivotPanelApplication.class).verify();
    }
}