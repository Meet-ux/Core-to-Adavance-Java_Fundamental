public class GCDExample {

    // Function to calculate GCD
    public static int findGCD(int a, int b) {
        // Base case: if b is 0, then GCD is a
        if (b == 0) {
            return a;
        }
        // Recursive call: GCD(b, a % b)
        return findGCD(b, a % b);
        // 36 60/36=24remainder
        // 36 24
        // 24 36/24=12remainder
        // 24 12
        // 12 24/12=0remainder means recursive case will be showed
        // 12  0
    }

    public static void main(String[] args) {
        int num1 = 36;
        int num2 = 60;

        int gcd = findGCD(num1, num2);
        System.out.println("GCD of " + num1 + " and " + num2 + " is: " + gcd);
    }
}
