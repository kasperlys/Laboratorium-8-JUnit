/**
 * Klasa reprezentująca sztuczny neuron.
 * @author Twoje Imię
 */
public class Neuron implements INeuronBase {
    public double[] weights;
    public double bias;
    /** Obiekt funkcji aktywacji implementujący IFunctional */
    public IFunctional fun;

    /**
     * Oblicza wyjście neuronu: y = f(sum(x_i * w_i) + bias)
     * @param input tablica wejściowa
     * @return wynik aktywacji
     */
    @Override
    public double calc(double[] input) {
        double s = 0;
        for (int i = 0; i < input.length; i++) {
            s += input[i] * weights[i];
        }
        s += bias;
        return fun.calc(s);
    }

    /**
     * Oblicza pochodne dla wag (uproszczony wsteczny przebieg).
     * @param y wartość wyjściowa neuronu
     * @return tablica pochodnych dla każdej wagi
     */
    @Override
    public double[] backward(double y) {
        double[] result = new double[weights.length];
        double dy = fun.backward(y);
        for (int i = 0; i < weights.length; i++) {
            result[i] = weights[i] * dy;
        }
        return result;
    }
}