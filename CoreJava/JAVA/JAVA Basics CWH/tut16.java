import java.util.Scanner;

public class tut16 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int age = input.nextInt();
        if (age < 18) {
            System.out.println("You are too young");
        }
        else if(age>=18 && age<40){
            System.out.println("YOU Are mature enough");
        }
        else {
            System.out.println("YOU Are more mature enough");
        }
    }
}
