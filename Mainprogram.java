import java.util.Scanner;

class Mainprogram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String Name = sc.nextLine("Thirumalai");
        int age = sc.nextInt(20);
        sc.nextLine(); // Consume the newline character left by nextInt()
        String city = sc.nextLine("Coimbatore");
        System.out.println("Name: " + Name);
        System.out.println("Age: " + age);
        System.out.println("City: " + city);

        sc.close();

    }
}