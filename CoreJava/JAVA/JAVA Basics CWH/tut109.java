@FunctionalInterface
interface MyInterface {
    void show();
}

public class tut109 {
    public static void main(String[] args) {
        // Using Anonymous Class
        MyInterface obj1 = new MyInterface() {
            @Override
            public void show() {
                System.out.println("Hello from Anonymous Class");
            }
        };
        obj1.show();

        // Using Lambda Expression
        MyInterface obj2 = () -> System.out.println("Hello from Lambda Expression");
        obj2.show();
    }
}
