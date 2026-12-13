//Multithreading by  extending Thread class
class MyClass extends Thread {
    public void run() {
        int i = 0;
        while (i < 40) {
            System.out.println("I AM DOING DSA NOW");
            i++;
        }
    }
}

class MyClass2 extends Thread {
    public void run() {
        int i = 0;
        while (i < 40) {
            System.out.println("I AM DOING DEVELOPMENT NOW");
            i++;
        }
    }
}

public class tut70 {
    public static void main(String[] args) {
        MyClass obj = new MyClass();
        MyClass2 obj2 = new MyClass2();
        obj.start();
        obj2.start();
    }
}
