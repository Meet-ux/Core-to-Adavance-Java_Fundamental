import java.util.*;
public class array3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] array = new int[size];
        boolean isAscending = true;//intialze as true 
        
        for(int i = 0 ; i<array.length;i++){
           array[i]=sc.nextInt();
        }
        for(int i = 0 ; i<array.length-1;i++){//-1 used cause it will not go out of bounds in array there is no next element of last
           if(array[i]>array[i+1]){
            isAscending = false;//It chsnges only once because there is not conditon that false to true 
        }
        }
        if(isAscending==true){
            System.out.println("YES IT IS ASCENDING ");
        }
        else{
            System.out.println("Not sorted ");
        }
        sc.close();

        
    }
}