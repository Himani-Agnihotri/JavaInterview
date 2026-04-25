package Shutdown;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ShutdownExample4 {
    public static void main(String args[]) throws InterruptedException {
        ExecutorService poolObj = Executors.newFixedThreadPool(5);
        poolObj.submit(()->{
            try{
                Thread.sleep(15000);
            }catch (Exception e){
            }
            System.out.println("new task");
        });
        poolObj.shutdownNow();
        System.out.println("Main thread unblocked and finished processing");
    }
}
