public class tut85 {

    public static int divide(int a , int b){
        try{
            int c = a/b;
            return c;
        }
        catch(Exception e){
            System.out.println(e);
            return -1;
        }
        finally{
            System.out.println("Cleaning all the resources Through Finally block");
        }
    }
    public static void main(String[] args) {

            int a = 0;
            while (a<10){
                try{
                    int k  = divide(10,0);
                    System.out.println(k);
                    break;
                }
                catch(Exception e){
                    System.out.println(e);
                }
                finally {
                    System.out.println("Running Finally block despite break statement in try block");
                }
                a++;
            }
    }
}