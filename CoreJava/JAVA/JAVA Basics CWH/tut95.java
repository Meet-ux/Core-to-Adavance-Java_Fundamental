import java.util.HashSet;

public class tut95 {
    public static void main(String[] args) {
        HashSet<Integer> obj1 =  new HashSet<Integer>();
        obj1.add(1);
        obj1.add(2);
        obj1.add(3);
        obj1.add(4);
        obj1.add(4);//This 4 is counted only once no reptition in hashset
        System.out.println(obj1);
    }
}
