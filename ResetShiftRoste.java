import java.util.Arrays;
import java.util.List;

class ResetShiftRoste {
    public static void main(String[] args) {

        String[] roster = { "Manager", "Worker", "Security" };

        // Step 1: Fill all array elements
        Arrays.fill(roster, "OPEN");

        System.out.println(Arrays.toString(roster));

        // Step 2: Convert array into List
        List<String> list = Arrays.asList(roster);

        System.out.println(list);

        // Step 3: Change list element
        list.set(1, "Worker");

        System.out.println(Arrays.toString(roster));

        // Step 4: Try to add a new element
        try {
            list.add("Manager");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot add elements");
        }
    }
}