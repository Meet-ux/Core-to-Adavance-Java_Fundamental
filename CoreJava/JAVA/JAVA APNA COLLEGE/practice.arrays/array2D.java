import java.util.Scanner;

public class array2D {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int rows = sc.nextInt();
            int cols = sc.nextInt();
            int[][] matrix = new int[rows][cols];
            //Taking input from user
            for(int i = 0 ; i<rows ; i++){//Rows
                for(int j = 0 ; j<cols ; j++){//Rows
                    matrix[i][j] = sc.nextInt();
                }    
            }

            //Showing output 
            for(int i = 0 ; i<rows ; i++){//rows
                for(int j = 0 ; j<cols ; j++){//cols
                    System.out.print(matrix[i][j]+" ");
                }
                System.out.println();
            }

            //To Show The index of given number
            System.out.println("Enter element you want to search ");
            int x = sc.nextInt();
            for(int i = 0 ; i<rows ; i++){
                for(int j = 0 ; j<cols ; j++){
                    if(matrix[i][j] == x){
                        System.out.println("The index value of x is  (" + i +" "+ j +")");
                    }
                }
                
            }
            sc.close();
        }
}    

