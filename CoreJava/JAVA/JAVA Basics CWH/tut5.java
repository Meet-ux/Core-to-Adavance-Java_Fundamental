import java.util.Scanner;

public class tut5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking integer input
        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        // Taking string input
        System.out.print("Enter your name: ");
        sc.nextLine(); // consume the leftover newline
        String name = sc.nextLine();

        // Output the input
        System.out.println("Your name is " + name + " and your age is " + age);
        
        sc.close();
    }
}
