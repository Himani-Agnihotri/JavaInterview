package Shutdown;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ShutdownExample2 {
    public static void main(String args[]){
        ExecutorService poolObj = Executors.newFixedThreadPool(5);
        poolObj.submit(()->{
            try{
                Thread.sleep(5000);
            }catch (Exception e){
            }
            System.out.println("new task");
        });
        poolObj.shutdown();
        System.out.println("Main thread unblocked and finished processing");
    }
}
