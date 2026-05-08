import com.example.Feline;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class FelineTests {

    @Spy
    private Feline felineSpy;

    @Test
    void eatMeatShouldReturnFoodAndCallGetFoodOnce() throws Exception {
        List<String> result = felineSpy.eatMeat();
        verify(felineSpy, times(1)).getFood(Mockito.any());
        assertEquals(List.of("Животные", "Птицы", "Рыба"), result);
    }

    @Test
    void getFamilyShouldReturnFeline() {
        assertEquals("Кошачьи", felineSpy.getFamily());
    }

    @Test
    void getKittensShouldReturnOne() {
        assertEquals(1, felineSpy.getKittens());
    }

    @Test
    void getKittensWithCountShouldReturnCount() {
        assertEquals(5, felineSpy.getKittens(5));
    }
}
