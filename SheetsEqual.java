import java.util.Arrays;

class SheetEqual {

    static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }

    static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        Object[][] a = {
                { "Ravi", 90 },
                { "Arun", 80 }
        };

        Object[][] b = {
                { "Ravi", 90 },
                { "Arun", 80 }
        };

        System.out.println(areSheetsEqual(a, b));

        System.out.println(sheetDigest(a));
        System.out.println(sheetDigest(b));
    }
}