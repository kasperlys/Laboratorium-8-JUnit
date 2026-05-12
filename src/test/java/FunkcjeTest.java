import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FunkcjeTest {
    @Test
    void testRelu() {
        // Dodajemy deltę 0.0, bo relu na intach jest dokładne
        assertEquals(5.0, Funkcje.relu(5.0), 0.0);
        assertEquals(0.0, Funkcje.relu(-5.0), 0.0);
    }

    @Test
    void testSigmoid() {
        // Tutaj delta jest niezbędna, bo Math.exp wprowadza ułamki
        assertEquals(0.5, Funkcje.sigmoid(0), 0.0001);
    }
}