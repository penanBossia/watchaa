package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.mapper;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.PivotDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class PivotDtoMapperTest {

    final PivotDtoMapper mapper = new PivotDtoMapperImpl();

    @Test
    void itShouldMapVariables() {
        // verify
        assertNull(mapper.mapVariables(null));
        assertThat(mapper.mapVariables(new ArrayList<>())).isEmpty();

        // given
        PivotDto.Variable var1 = new PivotDto.Variable("field1", "value1", "table1", "dest1");
        PivotDto.Variable var2 = new PivotDto.Variable("field2", "value2", "table2", "dest2");
        List<PivotDto.Variable> actual = List.of(var1, var2);

        // when
        List<PivotDto.Variable> expected = mapper.mapVariables(actual);

        // then
        assertThat(expected).isNotSameAs(actual);
        assertThat(expected).isEqualTo(actual);
    }

    @Test
    void itShouldMapIndividus() {
        // verify
        assertNull(mapper.mapIndividus(null));
        assertThat(mapper.mapIndividus(new ArrayList<>())).isEmpty();

        // given
        PivotDto.Variable var1 = new PivotDto.Variable("field1", "value1", "table1", "dest1");
        PivotDto.Variable var2 = new PivotDto.Variable("field2", "value2", "table2", "dest2");
        PivotDto.PivotIndividuDto individuDto = new PivotDto.PivotIndividuDto();
        individuDto.setPaneliste(true);
        individuDto.setIdIndividuPanelisteSF("idIndSF");
        individuDto.setIdIndividuSF("idIndSF");
        individuDto.setVariables(List.of(var1, var2));
        List<PivotDto.PivotIndividuDto> actual = List.of(individuDto);

        // when
        List<PivotDto.PivotIndividuDto> expected = mapper.mapIndividus(actual);

        // then
        assertThat(expected).isNotSameAs(actual);
        assertThat(expected).isEqualTo(actual);
    }

    @Test
    void itShouldMapEquipements() {
        // verify
        assertNull(mapper.mapEquipements(null));
        assertThat(mapper.mapEquipements(new ArrayList<>())).isEmpty();

        // given
        PivotDto.Variable var1 = new PivotDto.Variable("field1", "value1", "table1", "dest1");
        PivotDto.Variable var2 = new PivotDto.Variable("field2", "value2", "table2", "dest2");
        PivotDto.PivotEquipementDto equipementDto = new PivotDto.PivotEquipementDto();
        equipementDto.setId("idE");
        equipementDto.setVariables(List.of(var1, var2));
        List<PivotDto.PivotEquipementDto> actual = List.of(equipementDto);

        // when
        List<PivotDto.PivotEquipementDto> expected = mapper.mapEquipements(actual);

        // then
        assertThat(expected).isNotSameAs(actual);
        assertThat(expected).isEqualTo(actual);
    }
}