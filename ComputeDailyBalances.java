
import java.util.Arrays;

class ComputeDailyBalances {

    static double[] computeDailyBalances(double initialCapital, double[] factors) {

        double[] arr = factors.clone();

        Arrays.parallelPrefix(arr, (a, b) -> a * b);

        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i] * initialCapital;
        }

        return arr;
    }

    public static void main(String[] args) {

        double[] factors = { 1.01, 0.99, 1.02 };

        double[] result = computeDailyBalances(1000, factors);

        System.out.println(Arrays.toString(result));
    }
}
