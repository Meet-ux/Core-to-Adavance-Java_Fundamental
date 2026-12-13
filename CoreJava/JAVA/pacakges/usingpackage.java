package meetdetails;
import meetdetails.Rollnumber;
import meetdetails.id;
import meetdetails.name;


public class usingpackage {
    public static void main(String[] args) {
        System.out.println("Using package class in  packages folder");
        Rollnumber obj3 = new Rollnumber();
        obj3.main(args);
        System.out.println(obj3.x);
        System.out.println(obj3.y);
        System.out.println(obj3.z);
        //System.out.println(obj3.a);Not works as it has private access modifier

        rd obj4 = new rd();
        obj4.method();
    }
}