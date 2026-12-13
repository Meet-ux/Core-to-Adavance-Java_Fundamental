import java.util.Scanner;

public class FunctionFactorial {

    // Function to calculate factorial
    public static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact = fact*i;
        }
        return fact;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        
        // Call the factorial function
        int result = factorial(num);
        
        System.out.println("Factorial of " + num + " is: " + result);
        
        scanner.close();
    }
}
