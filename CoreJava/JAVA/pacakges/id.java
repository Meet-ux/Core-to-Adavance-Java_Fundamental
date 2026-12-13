package meetdetails1;
import meetdetails.Rollnumber;
class rd1 extends Rollnumber{
        void method() {
                System.out.println("Roll number is " + x);
                System.out.println("Roll number is " + y);
                //System.out.println("Roll number is " + z); Not works as it has default access modifier and it is not accessible to subclass of another package
                //System.out.println("Roll number is " + a); Not works as it has private access modifier
        }
}
public class id {
    public static void main(String[] args) {
        System.out.println("ID class in MEETDETAILS package");
    }
}
