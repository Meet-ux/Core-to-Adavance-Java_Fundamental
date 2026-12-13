import java.util.Scanner;
class CustomException extends Exception {
    public String toString()
    {
        return "Custom Exception occured Error occured";
    }
    public String getMessage()
    {
        return "I am an getMessage() you are out of tries";
    }
}
public class tut86 {
    public static void methood1() throws CustomException{
        Scanner input = new Scanner(System.in);
        int[] arr = new int[3];
        arr[0] = 1;
        arr[1] = 2;
        arr[2] = 3;

        int i =0;

        while(i<5){
            try{
                System.out.println("Enter the index of array");
                int a = input.nextInt();
                System.out.println(arr[a]);
                break;
            }
            catch(Exception e){
                System.out.println("Invalid INDEX");
            }
            i++;
        }
        if(i>=5){
            try{
                throw new CustomException();
            }
            catch(CustomException e){
                System.out.println(e.toString());
                System.out.println(e.getMessage());
            }
        }
    }
    public static void main(String[] args) {
            try{
                methood1();
            }
            catch(CustomException e){
                return;
            }
    }
}
