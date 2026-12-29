import java.util.Arrays;
import java.util.List;

class ResetShiftRoste {
    public static void main(String[] args) {

        String[] roster = { "Manager", "Worker", "Security" };

        
        Arrays.fill(roster, "OPEN");

        System.out.println(Arrays.toString(roster));

        
        List<String> list = Arrays.asList(roster);

        System.out.println(list);

        
        list.set(1, "Worker");

        System.out.println(Arrays.toString(roster));

        
        try {
            list.add("Manager");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot add elements");
        }
    }
}
