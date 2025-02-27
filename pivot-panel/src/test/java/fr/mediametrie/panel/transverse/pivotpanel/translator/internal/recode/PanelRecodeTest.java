package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.recode;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ModalityDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mockito;

import java.util.List;
import java.util.stream.Stream;

public class PanelRecodeTest {

    private PanelRecode panelRecode = new PanelRecode();

    public static Stream<Arguments> provideRecodeParameters() {
        return Stream.of(
                Arguments.of("1", Mockito.mock(List.class), "MMT"),
                Arguments.of("2", Mockito.mock(List.class), "PAME"),
                Arguments.of("3", Mockito.mock(List.class), "AIP"),
                Arguments.of("0", Mockito.mock(List.class), null),
                Arguments.of("0", Mockito.mock(List.class), null),
                Arguments.of(null, Mockito.mock(List.class), null)
        );
    }

    @ParameterizedTest
    @MethodSource("provideRecodeParameters")
    void testPanelRecode(String value, List<ModalityDto> modalities, String expected){

        String result = panelRecode.recode(value, modalities);
        Assertions.assertEquals(expected,result);


    }
}
