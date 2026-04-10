package Com.Gla.Threads;

public class Runner {
    public static void main(String[] args) {
         MyThreads1 t1=new MyThreads1();

         Thread t=new Thread(t1);
         t.start();

         MyThread2 t2=new MyThread2();
         t2.start();
    }
}
