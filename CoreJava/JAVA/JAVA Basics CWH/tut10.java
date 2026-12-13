public class tut10 {
    public static void main(String[] args) {

        // 1. Data Type of Expression
        int a = 10;
        float b = 5.5f;
        double result = a + b; // int + float = float → promoted to double

        System.out.println("--- Data Type Promotion ---");
        System.out.println("int a = " + a);
        System.out.println("float b = " + b);
        System.out.println("a + b = " + result + " (Stored in double)");

        // 2. Increment and Decrement Operators
        int x = 5;

        System.out.println("\n--- Increment & Decrement Operators ---");

        // Post-increment
        System.out.println("x = " + x);
        System.out.println("x++ = " + (x++)); // prints 5, then x becomes 6
        System.out.println("After x++, x = " + x);

        // Pre-increment
        System.out.println("++x = " + (++x)); // x becomes 7, then prints 7

        // Post-decrement
        System.out.println("x-- = " + (x--)); // prints 7, then x becomes 6
        System.out.println("After x--, x = " + x);

        // Pre-decrement
        System.out.println("--x = " + (--x)); // x becomes 5, then prints 5
    }
}
