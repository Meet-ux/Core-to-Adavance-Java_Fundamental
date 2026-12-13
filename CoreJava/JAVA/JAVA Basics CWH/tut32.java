public class tut32 {
    static void changeinteger(int x ){
        x = 1000;
    }

    static void changearray(int[] arr){
        arr[0] = 999;
    }

    static void greet(){
        System.out.println("GOOD MORNING. "+"greet1_called");
    }
    static void greet(String a){
        System.out.println("GOOD MORNING " + a+". greet2_called");
    }
    static void greet(String a,String b){
        System.out.println("GOOD MORNING " + a +" and "+b+". greet3_called");
    }
    public static void main (String[] args){
            //This will not change as copy of a is passed in method so integer won't change
            int a = 10;
            changeinteger(a);
            //System.out.println(a);


            //Array will be changed because the refrence is passed and all numbers is like object whose address stored in array so array is passed means there address is passed
            int[] array = {70,60,40,98,59};
            changearray(array);
            //System.out.println(array[0]);

            greet();
            greet("MEET");
            greet("MEET","HARRY");

    };

}
