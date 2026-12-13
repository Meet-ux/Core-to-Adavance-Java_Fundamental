//Inverted Half Pyramid Rotated By 180 degree
import java.util.*;
public class Pattern5 {
    public static void main(String[] args) {
        Scanner Input = new Scanner(System.in);
        int n = Input.nextInt();

        for(int i = 1 ; i<=n ; i++ ){//i(loop1) is always an Row and j(loop2) is column in star pattern 
            //Inner loop space print
            for(int j = 1 ; j<=n-i ; j++){
                System.out.print(" ");
            }
            //Inner loop star print
            for(int j = 1 ; j<=i ; j++){
                System.out.print("*");
            }
                System.out.println();
        }
        Input.close();
    }
}