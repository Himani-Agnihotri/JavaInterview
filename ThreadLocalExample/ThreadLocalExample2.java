package ThreadLocalExample;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadLocalExample2 {
    public static void main(String args[]){
        ThreadLocal<String> threadLocal = new ThreadLocal<>();
        ExecutorService poolObj = Executors.newFixedThreadPool(5);
        poolObj.submit(()->{
            threadLocal.set(Thread.currentThread().getName());
            threadLocal.remove();
        });

        for(int i=1;i<15;i++){
            poolObj.submit(()->{
               System.out.println(threadLocal.get());
            });
        }
    }
}
