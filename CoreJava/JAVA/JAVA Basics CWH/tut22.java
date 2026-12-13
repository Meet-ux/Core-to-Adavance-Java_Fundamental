import java.util.Scanner;

public class tut22 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter a number");
        int num = input.nextInt();
        int count = 1;

        do {
            System.out.println(num+" x "+count+" = "+(num * count));
            count++;
        }while (count<11);
    }
}
