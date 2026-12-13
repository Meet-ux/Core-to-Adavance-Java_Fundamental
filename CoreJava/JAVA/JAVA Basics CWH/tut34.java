public class tut34 {

    //The Recursive approach
    int fact(int n){
        if(n==1||n==0){
            return 1;
        }
        else{
            return n*fact(n-1);
        }
    }





    //The Iterative approach
    static int fact_iterative(int n){
        if(n==1||n==0){
            return 1;
        }
        int product = 1;
        for(int i = 1; i<=n ; i++){
            product *=i;
        };
        return product;
    }







    //To find the fibonacci series
    static int fib(int n){
        if(n==0){
            return 0;
        }
        else if(n==1){
            return 1;
        }

        else {
            return fib(n-1) + fib(n-2);
        }
    }





    //Using Iterative and forloop
    static int fib2(int n){
        int a = 0;
        int b = 1;
        for (int i = 1; i <= n; i++) {
            int next = a+b;
            a = b;
            b = next;
        }
        return a;
    }





    public static void main(String[] args) {


        tut34 obj = new tut34();
        int factorial = obj.fact(5);
        System.out.println(factorial);
         System.out.println("Factorial of 4 is "+fact_iterative(4));

        //Fibonacci From recursive approach
        int n = 5;
        for(int i=1; i<=n ; i++){
            System.out.print(fib(i)+" ");
        }

        //Fibonacci From Iterative approach
        System.out.println();

        System.out.println(fib2(5));
        for(int i=0 ; i<=n ; i++){
            System.out.print(fib2(i)+" ");
        }

    }
}
