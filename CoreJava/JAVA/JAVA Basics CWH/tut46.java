//Super keyword is used to call desired constructor of base class if base class many constructos or overloaded constructors
//If Super keyword is not used than the normal constructor is used

class Base1{
    public int x;
    Base1(){
        System.out.println("I AM DEFAULT CONSTRUCTOR OF BASE CLASS");
    }
    Base1(int x){
        System.out.println("I AM OVERLOADED CONSTRUCTOR OF BASE CLASS");
        this.x=x;
    }
}
class Derived1 extends Base1{
    public int a;
    public int b;

    Derived1(){
        System.out.println("I am default constructor of Derived1 ");
    }
    Derived1(int a, int b){
        super(a);
        System.out.println("I AM OVERLOADED CONSTRUCTOR OF Derived1 CLASS");
        this.a=a;
        this.b=b;
    }
}
class ChildofDerived1 extends Derived1{
    public int i;
    public int j;
    public int k;
    ChildofDerived1(){
        System.out.println("I am default constructor of ChildofDerived1 ");
    }

    ChildofDerived1(int i, int j, int k){
        super(i,j);
        System.out.println("I AM OVERLOADED CONSTRUCTOR of ChildofDerived1 ");
        this.i=i;
        this.j=j;
        this.k=k;
    }

}
public class tut46 {
    public static void main(String[] args){
        Base1 base1 = new Base1(3);
        System.out.println();
        Derived1 derived1 = new Derived1(1,3);
        System.out.println();
        ChildofDerived1 childofDerived1 = new ChildofDerived1(3,45,6);
        System.out.println();
    }
}
