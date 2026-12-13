//By runnable Interface doing multithreading(tasking)
class  MyThreadRunnable1 implements Runnable {
    public void run(){
            int i = 0;
            while(i<40000) {
                System.out.println("Running MyThreadRunnable1");
                i++;
            }
        }

}

class  MyThreadRunnable2 implements Runnable {
    public void run(){
            int i = 0;
            while(i<40000) {
                System.out.println("Running MyThreadRunnable2");
                i++;
            }
    }

}
public class tut71 {
    public static void main(String[] args) {
        //Make bullet object of class
        MyThreadRunnable1 bullet1 = new MyThreadRunnable1();
        //Make a gun1 object of inbuilt thread and Load bullet in the gun
        Thread gun1 = new Thread(bullet1);

        MyThreadRunnable2 bullet2 = new MyThreadRunnable2();
        Thread gun2 = new Thread(bullet2);
        //Then start the gun1 object of thread class and it will starts exeecution
        gun1.start();
        gun2.start();
    }
}
