import java.util.Arrays;

class ExtractWindow {

    static double[] extractWindow(double[] arr, int start, int end) {

        if (start < 0 || start > end) {
            throw new IllegalArgumentException();
        }

        return Arrays.copyOfRange(arr, 2, 5);
    }

    public static void main(String[] args) {

        double[] arr = { 10.5, 20.5, 30.5, 40.5, 50.5 };

        double[] result = extractWindow(arr, 2, 7);

        System.out.println(Arrays.toString(result));
    }
}