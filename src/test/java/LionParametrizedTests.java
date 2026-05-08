import com.example.Feline;
import com.example.Lion;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class LionParametrizedTests {

    private static Stream<Arguments> provideLionTestData() throws Exception {
        return Stream.of(
                Arguments.of(new Lion("Самец", new Feline()), true),
                Arguments.of(new Lion("Самка", new Feline()), false));
    }

    @ParameterizedTest
    @MethodSource("provideLionTestData")
    void doesHaveManeWithParams(Lion lion, boolean expected) {
        assertEquals(expected, lion.doesHaveMane());
    }
}