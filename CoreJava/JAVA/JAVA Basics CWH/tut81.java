import java.util.Scanner;

public class tut81 {
    public static void main(String[] args) {
        int[] a = new int[3];
        a[0] = 0;
        a[1] = 57;
        a[2] = 3;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Array Index you want to divide");
        int index = sc.nextInt();
        System.out.println("Enter number  you want to divide with");
        int number = sc.nextInt();

        try{
            System.out.println("The dividend at array index is "+a[index]);
            System.out.println("The number is "+number);
            System.out.println("The value after division is "+a[index]/number);
        }
        catch(ArithmeticException e){
            System.out.println("ArithmeticException occured");
            System.out.println(e);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("ArrayIndexOutOfBoundsException occured");
            System.out.println(e);
        }
        catch(Exception e){
            System.out.println("Exception occured");
            System.out.println(e);
        }


    }
}
