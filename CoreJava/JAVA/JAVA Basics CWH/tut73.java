class MyThr extends Thread{
    public MyThr(String name){
        super(name);
    }
    public MyThr(){}
    public void run(){
        System.out.println("EXTENDING THREAD CLASS");
    }
}


class MyThr2 implements Runnable{
    public void run(){
        System.out.println("IMPLEMENTING RUNNABLE INTERFACE");
    }
}


public class tut73 {
    public static void main(String[] args) {
        MyThr t1 = new MyThr("Meet");
        MyThr t2 = new MyThr(" PRAJAPAT");
        t1.start();
        t2.start();
        System.out.println("The id of thread1 is "+t1.getId());
        System.out.println("The id of thread1 is "+t2.getName());

        System.out.println("The id of thread2 is "+t2.getId());
        System.out.println("The id of thread2 is "+t2.getName());

        MyThr2 t3 = new MyThr2();
        Thread t4 = new Thread(t3,"THREAD_NAME 420");

        //System.out.println("The id of thread3 is "+t3.getId()); Not work because this methood is of Thread Class not runnable interface

        System.out.println("The id of thread4 is "+t4.getId());
        System.out.println("The id of thread4 is "+t4.getName());
        t4.start();
    }
}
