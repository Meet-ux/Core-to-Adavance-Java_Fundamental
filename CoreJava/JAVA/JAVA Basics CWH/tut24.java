public class tut24 {
    public static void main(String[] args) {

        System.out.println("Example of break:");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                System.out.println("Breaking at i = " + i);
                break; // stops the loop completely
            }
            System.out.println("i = " + i);
        }

        System.out.println("\nExample of continue:");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                System.out.println("Skipping i = " + i);
                continue; // skips this and move to rest of this iteration
            }
            System.out.println("i = " + i);
        }
    }
}
