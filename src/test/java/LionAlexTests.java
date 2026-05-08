import com.example.Feline;
import com.example.Lion;
import com.example.LionAlex;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LionAlexTests {
    Feline feline = new Feline();
    LionAlex alex = new LionAlex(feline);

    public LionAlexTests() throws Exception {
    }

    @Test
    void getKittensShouldReturnZero() {
        assertEquals(0, alex.getKittens());
    }

    @Test
    void getFriendsShouldReturnFriendsList(){
        assertEquals(List.of("Марти", "Глория", "Мелман"), alex.getFriends());
    }

    @Test
    void getPlaceOfLivingShouldReturnZoo(){
        assertEquals("Нью-Йоркский зоопарк", alex.getPlaceOfLiving());
    }
}
