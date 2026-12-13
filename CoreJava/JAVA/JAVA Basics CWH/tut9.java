public class tut9 {
    public static void main(String[] args) {

        // 1. Arithmetic (Left to Right)
        int result1 = 10 - 5 + 2; // (10 - 5) + 2 = 7
        System.out.println("Arithmetic (Left to Right): 10 - 5 + 2 = " + result1);

        // 2. Assignment (Right to Left)
        int a, b, c;

        a = b = c = 100; // same as: c = 100; b = c; a = b;
        System.out.println(b+c);
        System.out.println("Assignment (Right to Left): a = b = c = 100 -> a = " + a);

        // 3. Ternary (Right to Left)
        int age = 20;
        String message = (age < 18) ? "Minor" : (age < 60 ? "Adult" : "Senior");
        // Associativity: right to left → (age < 60 ? "Adult" : "Senior") is evaluated first
        System.out.println("Ternary (Right to Left): " + message);

        // 4. Logical AND (Left to Right)
        boolean andResult = true && false; // (true && false) && true = false
        System.out.println("Logical AND (Left to Right): true && false && true = " + andResult);

        // 5. Bitwise OR (Left to Right)
        int bitwise = 1 | 2 | 4; // (1 | 2) = 3 → 3 | 4 = 7
        System.out.println("Bitwise OR (Left to Right): 1 | 2 | 4 = " + bitwise);
    }
}
