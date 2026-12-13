import java.util.*;
public class array2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arrayInt = new int[size];  

        for(int i = 0; i<size ; i++){
            arrayInt[i] = sc.nextInt();
        }

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        
        for(int i = 0; i<size ;i++){
            if(arrayInt[i]>max){
                max = arrayInt[i];       
            }
            if(arrayInt[i]<min){
                min = arrayInt[i];        
            }  
        }
        System.out.println("Largest Number is " + max);
        System.out.println("Smallest Number is " + min);
        sc.close();
}
}
