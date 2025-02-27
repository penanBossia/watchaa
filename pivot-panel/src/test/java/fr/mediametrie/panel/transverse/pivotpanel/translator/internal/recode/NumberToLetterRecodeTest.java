package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.recode;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ModalityDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mockito;

import java.util.List;
import java.util.stream.Stream;

public class NumberToLetterRecodeTest {

    private NumberToLetterRecode numberToLetterRecode = new NumberToLetterRecode();

    public static Stream<Arguments> provideRecodeParameters() {
        return Stream.of(
                Arguments.of("1", Mockito.mock(List.class), "A"),
                Arguments.of("2", Mockito.mock(List.class), "B"),
                Arguments.of("3", Mockito.mock(List.class), "C"),
                Arguments.of("4", Mockito.mock(List.class), "D"),
                Arguments.of("5", Mockito.mock(List.class), "E"),
                Arguments.of("6", Mockito.mock(List.class), "F"),
                Arguments.of("7", Mockito.mock(List.class), "G"),
                Arguments.of("8", Mockito.mock(List.class), "H"),
                Arguments.of("0", Mockito.mock(List.class), null),
                Arguments.of(null, Mockito.mock(List.class), null)

        );
    }

    @ParameterizedTest
    @MethodSource("provideRecodeParameters")
    void testRecode(String value, List<ModalityDto> modalities, String expected){

        String result = numberToLetterRecode.recode(value, modalities);
        Assertions.assertEquals(expected, result);

    }

}
