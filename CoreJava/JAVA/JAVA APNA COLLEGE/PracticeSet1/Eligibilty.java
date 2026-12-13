import java.util.Scanner;

public class Eligibilty {
    public static void age(int n) {
        if(n>=18){
            System.out.println("Eligible");
        }
        else{
            System.out.println("Ineligible");
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
        age(a);
        input.close();

    }
}
