package fr.mediametrie.panel.transverse.pivotpanel.translator.internal.recode;

import fr.mediametrie.panel.transverse.pivotpanel.common.dto.ModalityDto;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mockito;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DefaultRecodeTest {

    private final DefaultRecode defaultRecode = new DefaultRecode();

    public static Stream<Arguments> provideRecodeParameters() {
        return Stream.of(
                // Test 1: Simple input value
                Arguments.of("testValue1", Mockito.mock(List.class)),

                // Test 2: Null value
                Arguments.of( null, Mockito.mock(List.class)),

                // Test 3: Empty value
                Arguments.of( "", Mockito.mock(List.class)),

                // Test 4: Value with special characters
                Arguments.of( "2", Mockito.mock(List.class)),

                // Test 5: Non-empty list of ModalityDto
                Arguments.of( "anotherTestValue", Mockito.mock(List.class))
        );

    }

    @ParameterizedTest
    @MethodSource("provideRecodeParameters")
    void recode_shouldReturnInputValue( String inputValue, List<ModalityDto> modalities
    ){

        String result = defaultRecode.recode(inputValue, modalities);
        assertEquals(inputValue, result, "The recode method should return the input value unchanged");

    }
}
