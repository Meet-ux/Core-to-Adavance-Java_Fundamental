//Diamond Pattern 
public class Pattern14 {
    public static void main(String[] args) {
        int n = 4;
        //For Upper Body 
        //For PRINTING rows
        for(int i = 1 ; i<=n ; i++){
            //For Printing Spaces
            for(int j=1; j<=n-i ; j++ ){
                System.out.print(" ");
            }
            //For PRinting Stars
            for(int j=1; j<=2*i-1 ; j++ ){
                System.out.print("*");
            }
            System.out.println();
        }
        //For Lower Body
        for(int i = n ; i>=1 ; i--){
            //For Printing Spaces
            for(int j=1; j<=n-i ; j++ ){
                System.out.print(" ");
            }
            //For PRinting Stars
            for(int j=1; j<=2*i-1 ; j++ ){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
