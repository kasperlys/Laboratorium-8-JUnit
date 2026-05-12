/**
 * Klasa zawierająca statyczne implementacje funkcji aktywacji.
 * Wykorzystywana w pierwszej fazie ćwiczeń (zad. 2b).
 */
public class Funkcje {

    public static double relu(double x) {
        return x < 0 ? 0 : x;
    }

    public static double sigmoid(double x) {
        return 1.0 / (1.0 + Math.exp(-x));
    }
}