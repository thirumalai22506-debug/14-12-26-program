import java.util.Arrays;

class GrowQueue {
    public static void main(String[] args) {

        String[] events = {"Event1", "Event2", "Event3"};

        String[] newEvents = Arrays.copyOf(events, 5);

        System.out.println(Arrays.toString(newEvents));
    }
}