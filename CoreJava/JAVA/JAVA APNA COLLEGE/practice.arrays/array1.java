import java.util.Scanner;

public class array1 {
    public static void main(String[] args) {
            
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the size of array");
            int size = sc.nextInt();
            int[] arraymarks = new int[size];

            for(int i = 0; i<size ;i++){
                arraymarks[i] = sc.nextInt();
            }

            for(int i = 0; i<size ;i++){
                System.out.print(arraymarks[i]+" ");
            }
            System.out.println("Enter the value whose you want to find ");
            int x = sc.nextInt();

            for(int i = 0; i<arraymarks.length ;i++){ //arraymarks.length == size
                if(arraymarks[i]==x){
                    System.out.println("The index value of x is " + i);
                }
            }
            sc.close();
}
}
