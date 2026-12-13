
class Base{
    public int x;
    public Base (){
        System.out.println("Constructor of Base class");
    }
    public void setX(int x) {
        System.out.println("Setting X for base class");
        this.x = x;
    }
    public void getX() {
        System.out.print("Getting X for base class :-");
        System.out.println(x);
    }
}

class Derived extends Base{
    public int y;

    public void setY(int y) {
        System.out.println("Setting Y for base class");
        this.y = y;
    }
    public void getY() {
        System.out.print("Getting Y for base class :- ");
        System.out.println(y);
    }
}
public class tut45 {
    public static void main(String[] args) {
        Base b = new Base();
        b.setX(10);
        b.getX();                                                                                                       //Base cannot call methoods of Derived class but derived call the methoods of base class if all are public

        Derived d = new Derived();
        //Calling Methoods of base class from object of derived
        d.setX(10);
        d.getX();
        //Calling methoods of derived/self class from object of derived
        d.setY(999);
        d.getY();
    }
}
