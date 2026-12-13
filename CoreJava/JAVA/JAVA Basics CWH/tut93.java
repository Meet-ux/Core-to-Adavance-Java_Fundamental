import java.util.ArrayDeque;

public class tut93 {
    public static void main(String[] args) {
        ArrayDeque<Integer> obj1 = new ArrayDeque<>();
        obj1.add(2);
        obj1.add(3);
        obj1.add(4);
        obj1.addFirst(1);
        obj1.addLast(100);
        System.out.println(obj1.getFirst());
        System.out.println(obj1.getLast());

        for(Integer element : obj1){
            System.out.println(element);
        }
    }
}
