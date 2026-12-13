abstract class Parent{
    abstract void greet();
}
class  Child extends Parent{
     void greet(){                                      //overriding the abstract methood OF parent class that why   able to extend/inherit the parent class"
         System.out.println("HELLO");
     };
}
abstract class child2 extends Parent{
    void dance(){                                      //NOT OVERRIDING THE ABSTRACT METHOOD BUT ABLE EXTEND PARENT CLASS BECAUSE THIS CLASS IS ALSO AN ABSTRACT CLASS
        System.out.println("DANCING");
    }
}
public class tut53 {
    public static void main(String[] args) {
        //Parent obj1 = new Parent();Not possible because the abstract class cannot be instansiated
        //child2 obj2    = new child2();

        Child obj = new Child();
        obj.greet();
    }
}
