import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ReLuTest {

    @Test
    void testForward() {

        ReLu r = new ReLu();

        assertEquals(5, r.calc(5));
        assertEquals(0, r.calc(-5));
    }

    @Test
    void testBackward() {

        ReLu r = new ReLu();

        assertEquals(1, r.backward(5));
        assertEquals(0, r.backward(0));
    }
}