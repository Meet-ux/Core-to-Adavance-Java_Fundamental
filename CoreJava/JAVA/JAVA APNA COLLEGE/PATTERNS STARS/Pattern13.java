//To Print the Palindromic Pattern
public class Pattern13 {
    public static void main(String[] args) {
        int n = 5;
        //OUTER LOOP FOR PRINTING THE ROWS 

        for(int i = 1;i<=n ; i++){
            //For Pritnting The Spaces 1st Loop
            for(int j = 1 ; j<=n-i ;j++){
                System.out.print(" ");
            }
            //For Printing the Numbers of First Half
            for(int j = i ; j>=1 ; j--){
                System.out.print(j);
            }
            //For Printing The NUmbers of Second Half 
            for(int j = 1 ; j<=i ; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
