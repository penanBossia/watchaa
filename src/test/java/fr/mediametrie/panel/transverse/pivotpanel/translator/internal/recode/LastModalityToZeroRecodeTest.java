package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.recode;

import com.tngtech.archunit.thirdparty.com.google.common.collect.Lists;
import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ModalityDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

public class LastModalityToZeroRecodeTest {

    private LastModalityToZeroRecode lastModalityToZeroRecode = new LastModalityToZeroRecode();

    public static Stream<Arguments> provideRecodeParameters() {
        List<ModalityDto> modalities = List.of(
                ModalityDto.builder().modalitySourceNumber(1).build(),
                ModalityDto.builder().modalitySourceNumber(2).build(),
                ModalityDto.builder().modalitySourceNumber(3).build(),
                ModalityDto.builder().modalitySourceNumber(4).build(),
                ModalityDto.builder().modalitySourceNumber(5).build()
        );
        return Stream.of(
                Arguments.of("1", modalities, "1"),
                Arguments.of("2", modalities, "2"),
                Arguments.of("3", modalities, "3"),
                Arguments.of("4", modalities, "4"),
                Arguments.of("5", modalities, "0"),
                Arguments.of(null, modalities, null),
                Arguments.of("1", Lists.newArrayList(), "1"),
                Arguments.of("2", Lists.newArrayList(), "2"),
                Arguments.of(null, Lists.newArrayList(), null)
        );
    }

    @ParameterizedTest
    @MethodSource("provideRecodeParameters")
    void testRecodeLastModalityToZero(String value, List<ModalityDto> modalities, String expected){

        String result = lastModalityToZeroRecode.recode(value, modalities);
        Assertions.assertEquals(expected, result);

    }

}
