package Shutdown;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ShutdownExample3 {
    public static void main(String args[]) throws InterruptedException {
        ExecutorService poolObj = Executors.newFixedThreadPool(5);
        poolObj.submit(()->{
            try{
                Thread.sleep(5000);
            }catch (Exception e){
            }
            System.out.println("new task");
        });
        poolObj.shutdown();
        boolean isTerminated = poolObj.awaitTermination(2, TimeUnit.SECONDS);
        System.out.println("isTerminated: "+ isTerminated);
        System.out.println("Main thread unblocked and finished processing");
    }
}
