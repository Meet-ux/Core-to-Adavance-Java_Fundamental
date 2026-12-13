import java.util.Scanner;

public class tut82 {
    public static void main(String[] args) {
        int[] a = new int[3];
        a[0] = 0;
        a[1] = 57;
        a[2] = 3;
        Scanner sc = new Scanner(System.in);


        boolean flag = true;
        String s = " ";
        while(flag){

            System.out.println("Enter Array Index "+s);
            int index = sc.nextInt();
            try{
                System.out.println("Welcome to the Code");
                try{
                    System.out.println("Number at index is " + a[index]);
                    flag = false;
                }
                catch(ArrayIndexOutOfBoundsException e){
                    System.out.println("Exception in Level 2");
                    System.out.println(e.getMessage());//Get message print error as a grammatical sentecne
                }
            }
            catch(Exception e){
                System.out.println("Exception in Level 1");
                System.out.println(e);
            }
            s = "again";
        }
        System.out.println("End of Program");
    }
}
