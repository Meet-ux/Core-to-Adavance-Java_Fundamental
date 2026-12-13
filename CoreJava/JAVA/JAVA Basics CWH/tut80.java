public class tut80 {
    public static void main(String[] args) {
        int a = 6000;
        int b = 0;

        try{
            int c = a/b;
            System.out.println("The division is "+c);
        }
        catch(Exception e){
            System.out.println("Code is giving an exception");
            System.out.println(e);
        }
        System.out.println("Reached End of Program");
    }
}
