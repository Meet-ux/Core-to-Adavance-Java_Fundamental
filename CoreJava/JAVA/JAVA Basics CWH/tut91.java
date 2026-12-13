import java.util.*;
public class tut91 {
    public static void main(String[] args) {
        ArrayList<Integer> l1 =  new ArrayList<>();
        ArrayList<Integer> l2 =   new ArrayList<>();

        l2.add(15);
        l2.add(20);
        l2.add(3);

        l1.add(1);
        l1.add(2);
        l1.add(3);
        l1.add(4);
        l1.addAll(l2);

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
