//Methood overriding in inheritance
class A{
    int x;
    void greet(){
        System.out.println("Hello GOOD MORNING");
    }
}
class B extends A{
    int b;

    @Override
    void greet(){
        System.out.println("Namaskar Suprabhat");
    }
}
public class tut48 {
    public static void main(String[] args) {
        A obj  = new A();
        B obj1 = new B();
        obj.greet();

        //This will call its own methood of greet rather than calling the methood of Base class
        obj1.greet();
    }
}
