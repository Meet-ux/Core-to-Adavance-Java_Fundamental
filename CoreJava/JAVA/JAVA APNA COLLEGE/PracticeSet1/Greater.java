import java.util.*;

public class Greater {
    public static void Great(int a , int b ) {
        if(a>b){
            System.out.println(a);
        }
        else{
            System.out.println(b);
        }
    }
    public static void main(String[] args) {
        Scanner input =  new Scanner(System.in);
        int a = input.nextInt();
        int b = input.nextInt();
        Great(a, b);
        input.close();
        
    }
}

