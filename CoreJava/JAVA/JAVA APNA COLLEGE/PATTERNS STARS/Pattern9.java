//Half Pyramid  Pattern with 0 and 1 to print 
import java.util.*;
public class Pattern9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = 0;
        for(int i = 1; i<=a ; i++){
            for(int j = 1 ; j<=i ; j++){
                System.out.print(b+" ");
                if(b==0){
                    b=1;
                }
                else if(b==1){
                    b=0;
                }
            }
                System.out.println();
                sc.close();
        }
    }
}
