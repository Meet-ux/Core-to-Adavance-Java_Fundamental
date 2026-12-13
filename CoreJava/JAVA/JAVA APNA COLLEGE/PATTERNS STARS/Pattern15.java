public class Pattern15 {
    public static void main(String[] args) {
        int n = 5;
        //Upper body
        for(int i = 0 ; i<n ; i++){
            //for Stars
            for(int j = i  ; j<=n-1 ; j++){
                System.out.print("*"+" ");
            }
            //for spaces
            for(int j = 0 ; j<2*i ; j++){
                System.out.print(" "+" ");
            }
            //for Stars again
            for(int j = i ; j<=n-1 ; j++){
                System.out.print("*"+" ");
            }
            System.out.println();
    }

        //Lower body
        for(int i=n-1  ; i>=0 ; i--){
            //for Stars
            for(int j = i  ; j<=n-1 ; j++){
                System.out.print("*"+" ");
            }
            //for spaces
            for(int j = 0 ; j<2*i ; j++){
                System.out.print(" "+" ");
            }
            //for Stars again
            for(int j = i ; j<=n-1 ; j++){
                System.out.print("*"+" ");
            }
            if (i != 0) {
            System.out.println();
}
        }

    }
}

