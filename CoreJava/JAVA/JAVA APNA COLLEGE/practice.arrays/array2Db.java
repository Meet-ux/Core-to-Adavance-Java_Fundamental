import java.util.*;


public class array2Db {
   public static void main(String args[]) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      int m = sc.nextInt();


      int matrix[][] = new int[n][m];
      for(int i=0; i<n; i++) {//i as rows
           for(int j=0; j<m; j++) {//j as coloumns 
               matrix[i][j] = sc.nextInt();
           }
      }


      System.out.println("The transpose is : ");
      //To print transpose
      for(int j=0; j<m ;j++) {//j as rows and runs till less than m
          for(int i=0; i<n; i++) {//i as rows and runs till less than n 
              System.out.print(matrix[i][j]+" ");
          }
          System.out.println();
      }
      sc.close();
   }
        
}
