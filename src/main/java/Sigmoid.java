public class Sigmoid implements IFunctional {

    @Override
    public double calc(double x) {
        return 1.0 / (1.0 + Math.exp(-x));
    }

    @Override
    public double backward(double y) {
        return y * (1 - y);
    }
}