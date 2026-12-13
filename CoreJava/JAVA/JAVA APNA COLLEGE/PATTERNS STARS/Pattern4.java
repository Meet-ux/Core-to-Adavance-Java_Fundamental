//Inverted Half PYramid Star Pattern
import java.util.*;
public class Pattern4 {
    public static void main(String[] args) {
        Scanner Input = new Scanner(System.in);
        int n = Input.nextInt();
        for(int i = n ; i>=1 ; i-- ){//i(loop1) is always an Row and j(loop2) is column in star pattern 
            for(int j = 1 ; j<=i ; j++){
                System.out.print("*");
            }
                System.out.println();
        }
        Input.close();
    }
}
