package MultithreadingLec2;

public class DaemonExample {
    public static void main(String args[]){
        SharedRes sharedRes = new SharedRes();
        System.out.println("Main Thread Started");

        Thread t1 = new Thread(()->{
            System.out.println("Thread 1 calling produce method");
            sharedRes.produceItem();
        });

        t1.start();
        t1.setDaemon(true);
        System.out.println("Main Thread Finished");

    }
}
