import java.util.Scanner;

public class tut13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking string input
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        // Taking age input
        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        // Taking float input
        System.out.print("Enter your percentage: ");
        float percent = sc.nextFloat();

        // Output using format specifiers
        System.out.println("\n--- Output using printf and format specifiers ---");
        System.out.printf("Name      : %s\n", name);
        System.out.printf("Age       : %d years\n", age);
        System.out.printf("Percentage: %.2f%%\n", percent); // %.2f formats float to 2 decimal places
        // %% prints a literal %
        
        sc.close();
    }
}
