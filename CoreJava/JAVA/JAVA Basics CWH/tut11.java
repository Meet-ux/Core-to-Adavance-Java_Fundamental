import java.util.Scanner;

public class tut11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take 5 subject marks
        System.out.print("Enter marks for Subject 1: ");
        float sub1 = sc.nextFloat();

        System.out.print("Enter marks for Subject 2: ");
        float sub2 = sc.nextFloat();

        System.out.print("Enter marks for Subject 3: ");
        float sub3 = sc.nextFloat();

        System.out.print("Enter marks for Subject 4: ");
        float sub4 = sc.nextFloat();

        System.out.print("Enter marks for Subject 5: ");
        float sub5 = sc.nextFloat();

        // Calculate total and percentage
        float total = sub1 + sub2 + sub3 + sub4 + sub5;
        float percentage = (total / 500) * 100;

        // Print the result
        System.out.println("Total Marks = " + total + " out of 500");
        System.out.println("Percentage = " + percentage + "%");

        sc.close();
    }
}
