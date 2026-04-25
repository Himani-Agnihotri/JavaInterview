package ScheduleThreadPoolExecutor;

import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduleThreadPoolExecutorExample2 {
    public static void main(String args[]){
        ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(5);
        Future<String> futureObj = scheduledExecutorService.schedule(()->{
            return  "Hello";
         }, 5 , TimeUnit.SECONDS);
        try{
            System.out.println(futureObj.get());
        }catch (Exception e){

        }
    }
}
