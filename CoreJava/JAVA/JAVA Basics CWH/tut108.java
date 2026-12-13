/**
 * Demonstrates important annotations in Java.
 */
class parent {
    public void showMessage() {
        System.out.println("Message from Parent");
    }
}

public class tut108 extends parent {

    /**
     * @Override tells the compiler this method overrides a parent method.
     */
    @Override
    public void showMessage() {
        System.out.println("Message from Child");
    }

    /**
     * @Deprecated marks this method as outdated.
     * Using it will show a warning in IDE/compile time.
     */
    @Deprecated
    public void oldMethod() {
        System.out.println("This is an old method, do not use.");
    }

    /**
     * @SuppressWarnings tells the compiler to ignore specific warnings.
     */
    @SuppressWarnings("unused")
    public void unusedMethod() {
        int x = 100; // normally would give "unused variable" warning
    }

    /**
     * Main method to test annotations.
     */
    public static void main(String[] args) {
        tut108 obj = new tut108();
        obj.showMessage();

        // Using a deprecated method
        obj.oldMethod();
    }
}
