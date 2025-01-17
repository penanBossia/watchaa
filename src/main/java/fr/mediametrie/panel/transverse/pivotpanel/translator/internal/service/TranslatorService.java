package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.service;

import fr.mediametrie.panel.transverse.pivotpanel.translator.TranslatorInterface;
import fr.mediametrie.panel.transverse.pivotpanel.translator.externel.dto.PivotDto;
import fr.mediametrie.panel.transverse.pivotpanel.translator.externel.event.PivotProcessedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@RequiredArgsConstructor
@Service
public class TranslatorService implements TranslatorInterface {

    private final ApplicationEventPublisher events;

    @Override
    @Transactional
    public PivotDto translate(String filePath) {

        // conversion csv => pivot
        // appel à rdm
        // controle
        // mapping pivot => pivotDto
        // push event vers router
        PivotDto dto = PivotDto.builder().id(1).libelleCourt("PDR").build();
        events.publishEvent(new PivotProcessedEvent(dto));
        return dto;
    }
}
