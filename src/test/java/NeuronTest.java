import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NeuronTest {

    @Test
    void testNeuronWithRelu() {
        Neuron n = new Neuron();
        n.weights = new double[]{1.0, 2.0};
        n.bias = 1.0;
        n.fun = new ReLu(); // Używamy klasy implementującej interfejs

        double[] input = {2.0, 3.0};
        // s = (2*1 + 3*2) + 1 = 9.0
        // ReLu(9) = 9.0
        assertEquals(9.0, n.calc(input));
    }

    @Test
    void testNeuronBackward() {
        Neuron n = new Neuron();
        n.weights = new double[]{0.5, 2.0};
        n.fun = new ReLu();

        // Jeśli y = 5 (dodatnie), pochodna ReLu to 1.
        // backward = weight * 1
        double[] grads = n.backward(5.0);
        assertArrayEquals(new double[]{0.5, 2.0}, grads);
    }

    @Test
    void testSigmoidValues() {
        Sigmoid s = new Sigmoid();
        assertEquals(0.5, s.calc(0), 0.001);
        // Sigmoid(100) powinno być bliskie 1
        assertTrue(s.calc(100) > 0.99);
    }
}