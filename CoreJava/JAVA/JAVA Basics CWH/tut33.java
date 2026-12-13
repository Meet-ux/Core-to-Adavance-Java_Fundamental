public class tut33 {
    static int sum(int x , int ...varArgs){//Syntax of VariableArgument
                int result = 0;
               for(int a : varArgs){
                   result +=a;
               }
               return result+x;

    };
    public static void main(String[] args) {
        System.out.println(sum(10,2,3));
    }
}
