class MyThr4 extends Thread{
    public void run(){
        int i = 0;
        while(i<400){
            System.out.println("RUNNING THREAD 4");
            try {
                Thread.sleep(455);
            } catch (Exception e) {
                System.out.println(e);
            }
            i++;
        }
    }
}
class MyThr5 extends Thread{
    public void run(){
        int i = 0;
        while(i<400){
            System.out.println("RUNNING THREAD 5");
            i++;
        }
    }
}
public class tut75 {
    public static void main(String[] args) {
        MyThr4 t1 = new MyThr4();
        MyThr5 t2 = new MyThr5();
          t1.start();
//        try {
//            t1.join();
//        } catch (Exception e) {
//            System.out.println(e);
//        }
        t2.start();
    }
}
