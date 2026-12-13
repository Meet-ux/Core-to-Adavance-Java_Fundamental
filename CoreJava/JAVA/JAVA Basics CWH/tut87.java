/*
  Exercise 6 : You have to create a custom calculator with the  following operation
  1. + --> Addition
  2. - --> Subtraction
  3. * --> Multiplication
  4. / --> Division
  Which Throws the following Exceptions:
  1. Invalid input Exception ex 8 "&" 9
  2. Cannot Divide by 0 Exception
  3. Max Input Exception if any of the inputs is greater than 100000
  4. Max Multiplier Reached Exception --Don't allow any multiplication input to be greater than 7000
*/

import java.util.Scanner;

class myException1 extends Exception{
    @Override
    public String toString() {
        return "Operator Error Exception";
    }
    public String getMessage(){
        return "Please Enter Valid Operation Like + , - , / , * ";
    }
}
class myEx2 extends Exception{
    @Override
    public String toString() {
        return "Divide By Zero Exception";
    }
    public String getMessage(){
        return "Cant Divide By Zero Exception";
    }
}

class myException3 extends Exception{
    @Override
    public String toString() {
        return "Input is Out of Bounds Exception";
    }
    public String getMessage(){
        return "Enter Input Less Than 100000";
    }
}

class myException4 extends Exception{
    @Override
    public String toString() {
        return "Multiplier Out of Bounds Exception";
    }
    public String getMessage(){
        return "Multipliers Input Should Be less Than 7000";
    }
}

public class tut87 {

    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter Operation + , - , * , / ");
            char op = sc.next().charAt(0);
            System.out.println("Enter Value1");
            int a = sc.nextInt();
            System.out.println("Enter Value2");
            int b = sc.nextInt();

            if(op != '+' &&  op != '-' && op != '*' && op != '/'){
            try{
                throw new myException1();
            }
            catch(myException1 e){
                System.out.println(e);
                return;
            }
            };
            if(op == '/'){
                if(b==0){
                    try{
                        throw new myEx2();
                    }
                    catch(myEx2 e){
                        System.out.println(e);
                        return;

                    }
                }
            };
            if(a>100000||b>100000){
                try{
                    throw new myException3();

                }
                catch(myException3 e){
                    System.out.println(e);
                    return;
                }
            };

            if ( op=='*' && (a>7000||b>7000 )){
                try{
                    throw new myException4();
                }
                catch(myException4 e){
                    System.out.println(e);
                    return;
                }
            };
            int c ;
            if(op == '+'){
                 c = a+b;
                System.out.println(c);
            }
            else if(op == '-'){
                c =  a-b;
                System.out.println(c);
            }
            else if(op == '*'){
                c = a*b;
                System.out.println(c);
            }
            else if(op == '/'){
                c  =a/b;
                System.out.println(c);
            }


    }
}
