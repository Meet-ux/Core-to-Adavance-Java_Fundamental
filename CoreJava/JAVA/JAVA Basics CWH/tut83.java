import java.util.Scanner;

class MyException extends Exception{
    public String toString(){//Called when sout(e)  is used. This message will print instead of exception
        return "I am toString Methood";
    }
    public String getMessage(){
        return "I am to getMessage Methood";
    }
}
class MyException2 extends Exception{
    public String toString(){//Called when sout(e)  is used. This message will print instead of exception
        return "Age should be under 125";
    }
    public String getMessage(){
        return "Enter the valid age";
    }
}
public class tut83 {
    public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
        System.out.println("Enter Your age for caaryon");
            int age = input.nextInt();
           if(age>125){
               try {
//               throw new MyException();
//               throw new ArithmeticException("MEET IS PRINTED");
                   throw  new MyException2();
               }
               catch(Exception e){
                   System.out.println(e.getMessage());//Print String under Arithmeticexception("MEET IS PRINTED")
                   System.out.println(e.toString());//If used with custom class print desired values and if used with inbuilt class print the inbuilt exception
                   e.printStackTrace();//Print the details where is the error where is exception is occurred and handled
               }
           }
        System.out.println("End of Program");
    }
}
