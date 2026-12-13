public class tut17 {
    public static void main(String[] args) {
        int age = 20;
        int marks = 85;

        // Using relational operators inside logical operators
        if ((age >= 18) && (marks > 60)) {
            System.out.println("You are eligible for the exam.");
        } else {
            System.out.println("You are NOT eligible for the exam.");
        }

        // Another example with OR
        if ((marks > 90) || (age < 18)) {
            System.out.println("Special case!");
        }

        // Example with NOT
        boolean isStudent = true;
        if (!isStudent) {
            System.out.println("Not a student");
        } else {
            System.out.println("Is a student");
        }
    }
}
