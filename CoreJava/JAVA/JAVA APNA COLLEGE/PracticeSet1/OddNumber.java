import java.util.*;
public class OddNumber {
    public static void Odd(int n) {
        int sum = 0;
        for(int i = 1; i<=n ;i=i+2){
            sum = sum+i;
        }
        System.out.println(sum);
    }
    public static void main(String[] args) {
        Scanner input =  new Scanner(System.in);
        int n = input.nextInt();
        Odd(n);
        input.close();
    }
}
