import com.example.Cat;
import com.example.Feline;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class CatTests {

    Cat cat = new Cat(new Feline());

    @Test
    void getSoundShouldReturnMeow() {
        assertEquals("Мяу", cat.getSound());
    }

    @Test
    void getFoodShouldReturnPredatorsFood() throws Exception {
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        assertEquals(expectedFood, cat.getFood());
    }

}
