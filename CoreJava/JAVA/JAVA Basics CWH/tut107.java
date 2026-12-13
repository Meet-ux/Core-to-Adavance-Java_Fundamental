/**
 * This is a sample class for demonstrating JavaDoc in Java.
 * Class Name: tut107
 *
 * @author Meet
 * @version 1.0
 * @since 2025-09-06
 */
public class tut107 {

    /**
     * Adds two integers and returns the sum.
     *
     * @param a first number
     * @param b second number
     * @return sum of a and b
     */
    public int add(int a, int b) {
        return a + b;
    }

    /**
     * Subtracts second integer from first integer.
     *
     * @param a first number
     * @param b second number
     * @return result of a - b
     */
    public int subtract(int a, int b) {
        return a - b;
    }

    /**
     * Main method to test the calculator methods.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        tut107 calc = new tut107();
        System.out.println("Addition: " + calc.add(10, 5));
        System.out.println("Subtraction: " + calc.subtract(10, 5));
    }
}
