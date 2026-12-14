import java.util.Arrays;

class FindOrInsertionSlot {
    public static void main(String[] args) {

        long[] timestamps = { 10, 20, 30, 40, 50, 60 };

        int fromIndex = 1;
        int toIndex = 5;
        long targetKey = 35;

        int result = Arrays.binarySearch(
                timestamps, fromIndex, toIndex, targetKey);

        if (result < 0) {
            result = -result - 1;
        }

        System.out.println("Insertion index: " + result);
    }
}