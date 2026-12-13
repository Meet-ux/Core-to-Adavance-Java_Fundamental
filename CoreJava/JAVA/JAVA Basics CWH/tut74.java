class MyThr3 extends Thread{
    public MyThr3(String name){
        super(name);
    }
    public MyThr3(){}
    public void run(){
        int i =0;
        while(i<40){
            System.out.println(this.getName());
            i++;
        }
    }
}

public class tut74 {
    public static void main(String[] args) {
        MyThr3 t1 = new MyThr3("Meet Task 1");
        MyThr3 t2 = new MyThr3("Meet Task 2 (MOST IMPORTANT) ");
        MyThr3 t3 = new MyThr3("Meet Task 3");
        MyThr3 t4 = new MyThr3("Meet Task 4");
        MyThr3 t5 = new MyThr3("Meet Task 5 ");

        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.MAX_PRIORITY);
        t3.setPriority(Thread.NORM_PRIORITY);
        t4.setPriority(Thread.NORM_PRIORITY);
        t5.setPriority(Thread.MIN_PRIORITY);

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
    }
}
