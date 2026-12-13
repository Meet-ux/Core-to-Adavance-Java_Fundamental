class tut79 {
    public static void main(String[] args) {

        // ✅ Correct code
        System.out.println("Correct code: Hello World");

        // ❌ Syntax error (uncomment this line to see the error)
        // System.out.println("Missing semicolon")  // <-- no semicolon

        // ❌ Runtime logical error
        int a = 10;
        int b = 0;
        // This compiles fine, but at runtime it will throw ArithmeticException
        System.out.println("Runtime error: " + (a / b));
    }
}
