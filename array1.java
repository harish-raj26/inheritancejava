
import java.util.Arrays;

public class array1{

    public static double[] extractWindow(double[] samples, int start, int end) {

        if (start < 0 || start > end) {
            throw new IllegalArgumentException("Invalid range");
        }

        double[] result = Arrays.copyOfRange(samples, start, end);

        if (end > samples.length) {
            Arrays.fill(result, samples.length - start, result.length, -1.0);
        }

        return result;
    }

    public static void main(String[] args) {

        double[] samples = {10.5, 20.5, 30.5, 40.5, 50.5};

        double[] result = extractWindow(samples, 2, 7);

        System.out.println(Arrays.toString(result));
    }
}
