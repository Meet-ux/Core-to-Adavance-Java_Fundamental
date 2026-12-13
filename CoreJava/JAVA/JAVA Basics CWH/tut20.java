// ROCK PAPER SCISSORS GAME
import java.util.Random;
import java.util.Scanner;

public class tut20{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Enter number of rounds: ");
        int testcase = input.nextInt();

        int userpoints = 0;
        int computerpoints = 0;

        while (testcase-- > 0) {
            int comp = rand.nextInt(3) + 1; // computer choice
            System.out.print("Enter your choice (1=Rock, 2=Paper, 3=Scissors): ");
            int user = input.nextInt(); // no (3) here

            if (user < 1 || user > 3) {
                System.out.println("Invalid input! Skipping round.");
                continue;
            }

            // Game logic
            if (comp == 1 && user == 1) {
                // draw
            } else if (comp == 2 && user == 1) {
                computerpoints++;
            } else if (comp == 3 && user == 1) {
                userpoints++;
            } else if (comp == 1 && user == 2) {
                userpoints++;
            } else if (comp == 2 && user == 2) {
                // draw
            } else if (comp == 3 && user == 2) {
                computerpoints++;
            } else if (comp == 1 && user == 3) {
                computerpoints++;
            } else if (comp == 2 && user == 3) {
                userpoints++;
            } else if (comp == 3 && user == 3) {
                // draw
            }

            System.out.println("Computer chose: " + comp);
        }

        // Final result
        if (computerpoints > userpoints) {
            System.out.println("Computer: " + computerpoints + " | User: " + userpoints);
            System.out.println("COMP WIN");
        } else if (userpoints > computerpoints) {
            System.out.println("User: " + userpoints + " | Computer: " + computerpoints);
            System.out.println("USER WIN");
        } else {
            System.out.println("DRAW! Both have " + userpoints + " points.");
        }
    }
}
