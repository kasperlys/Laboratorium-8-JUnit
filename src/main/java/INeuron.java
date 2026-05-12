public interface INeuronBase {

    double calc(double[] input);

    double[] backward(double y);
}