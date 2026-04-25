package Shutdown;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ShutdownExample1 {
    public static void main(String args[]){
        ExecutorService poolObj = Executors.newFixedThreadPool(5);
        poolObj.submit(()->{
            System.out.println("Thread going to start its work");
        });
        poolObj.shutdown();
        poolObj.submit(()->{
            System.out.println("Thread going to start its work");
        });
    }
}
