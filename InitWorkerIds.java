
import java.util.Arrays;

class InitWorkerIds {

    static void initWorkerIds(String[] workerIds, String prefix) {

        if (workerIds.length >= 10000) {
            Arrays.parallelSetAll(workerIds,
                    i -> prefix + "-" + String.format("%03d", i));
        } else {
            Arrays.setAll(workerIds,
                    i -> prefix + "-" + String.format("%03d", i));
        }
    }

    public static void main(String[] args) {

        String[] arr = new String[3];

        initWorkerIds(arr, "worker");

        System.out.println(Arrays.toString(arr));
    }
}
