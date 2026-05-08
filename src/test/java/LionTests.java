import com.example.Feline;
import com.example.Lion;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class LionTests {

    @Mock
    Feline feline = new Feline();

    Lion lion = new Lion("Самец", new Feline());

    public LionTests() throws Exception {
    }

    @Test
    void lionCanWorkWithAnyFelineImplementation() throws Exception {
        when(feline.getKittens()).thenReturn(10);
        when(feline.getFamily()).thenReturn("НеКошачьи");
        Lion lion = new Lion("Самец", feline);
        assertEquals(10, lion.getKittens());
        assertEquals("НеКошачьи", lion.getFamily());
        assertTrue(lion.doesHaveMane());
    }

    @Test
    void doesHaveManeWrongSexShouldThrowException() {
        assertThrows(Exception.class, () -> new Lion("Не определен", feline));
    }

    @Test
    void getKittensShouldReturnOne() {
        assertEquals(1, lion.getKittens());
    }

    @Test
    void getFamilyShouldReturnFamily() {
        assertEquals("Кошачьи", lion.getFamily());
    }

    @Test
    void getFoodShouldReturnPredator() throws Exception {
        assertEquals(List.of("Животные", "Птицы", "Рыба"), lion.getFood());
    }
}
