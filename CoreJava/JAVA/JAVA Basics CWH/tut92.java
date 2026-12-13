import java.util.ArrayList;
import java.util.LinkedList;

public class tut92 {
    public static void main(String[] args) {
        LinkedList<Integer> l1 =  new LinkedList<>();
        LinkedList<Integer> l2 =   new LinkedList<>();

        l2.add(15);
        l2.add(20);
        l2.add(3);

        l1.add(1);
        l1.add(2);
        l1.add(3);
        l1.add(4);
        l1.addAll(l2);
        l1.addLast(999);
        l1.addFirst(111);
        l1.removeFirstOccurrence(3);

        System.out.println(l1.indexOf(3));

        System.out.println(l1.lastIndexOf(3));

        System.out.println(l1.contains(15));;
        System.out.println();


        //l1.clear();
        //l1.remove(6);
        //l1.forEach(System.out::println);
        //l1.ensureCapacity(300);

        for(int i = 0 ; i< l1.size() ; i++){
            System.out.println(l1.get(i));
        }
    }
}
