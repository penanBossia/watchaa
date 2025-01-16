package fr.mediametrie.panel.transverse.pivotpanel.config;

import fr.mediametrie.panel.transverse.pivotpanel.adapters.externel.GPanRoutingAdapter;
import fr.mediametrie.panel.transverse.pivotpanel.adapters.externel.SFRoutingAdapter;
import fr.mediametrie.panel.transverse.pivotpanel.adapters.file.CSVFileReaderAdapter;
import fr.mediametrie.panel.transverse.pivotpanel.domain.router.DataRouter;
import fr.mediametrie.panel.transverse.pivotpanel.domain.translator.FileTranslatorUseCase;
import fr.mediametrie.panel.transverse.pivotpanel.domain.translator.FileTranslatorService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PivotPanelConfig {

    @Bean
    public DataRouter dataRouter(GPanRoutingAdapter gpanRoutingAdapter, SFRoutingAdapter sfRoutingAdapter) {
        return new DataRouter(gpanRoutingAdapter, sfRoutingAdapter);
    }

    @Bean
    public FileTranslatorUseCase fileTranslator(CSVFileReaderAdapter fileReaderAdapter, DataRouter dataRouter) {
        return new FileTranslatorService(fileReaderAdapter, dataRouter);
    }
}
