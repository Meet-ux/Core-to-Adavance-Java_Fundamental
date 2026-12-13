import java.util.Scanner;

public class Count {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int posCount = 0;
        int negCount = 0;
        int zeroCount = 0;
        char choice;

        do {
            System.out.print("Enter a number: ");
            int number = input.nextInt();

            if (number > 0) {
                posCount++;
            } else if (number < 0) {
                negCount++;
            } else {
                zeroCount++;
            }

            System.out.print("Do you want to enter another number? (y/n): ");
            choice = input.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        System.out.println("\n--- Result ---");
        System.out.println("Total positive numbers: " + posCount);
        System.out.println("Total negative numbers: " + negCount);
        System.out.println("Total zeros: " + zeroCount);

        input.close();
    }
}
