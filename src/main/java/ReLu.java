public class ReLu implements IFunctional {

    @Override
    public double calc(double x) {
        return x < 0 ? 0 : x;
    }

    @Override
    public double backward(double y) {
        return y <= 0 ? 0 : 1;
    }
}