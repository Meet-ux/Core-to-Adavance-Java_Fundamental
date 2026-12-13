class NegativeRadiusException extends Exception{
    public String toString(){//Called when sout(e)  is used. This message will print instead of exception
        return "Radius Should be Greater than 0";
    }
    public String getMessage(){
        return "Enter the valid radius";
    }
}
public class tut84 {
    public static int divide(int a , int b ) throws ArithmeticException{
       return a/b;
    }
    public static double area(int r )throws NegativeRadiusException{
        if(r<0){
            throw new NegativeRadiusException();
        }
        return Math.PI*r*r;
    }

    public static void main(String[] args) {
        try{
//            int c = divide(6,0);
            double d = area(-1);
            System.out.println(d);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            System.out.println(e);
        }
        System.out.println("End of The Program");
    }
}
