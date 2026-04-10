package Com.Gla.Threads;

public class MyThreads1 implements Runnable {

    @Override
    public void run() {
        System.out.println("Priya");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

