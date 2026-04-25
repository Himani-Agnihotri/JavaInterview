package ScheduleThreadPoolExecutor;

import java.sql.Time;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduleThreadPoolExecutorExample3 {
    public static void main(String args[]){
        ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(5);
        Future<?> futureObj = scheduledExecutorService.scheduleAtFixedRate(()->{
            System.out.println("hello");
        },3,5, TimeUnit.SECONDS);

        try{
            Thread.sleep(6000);
            futureObj.cancel(true);
        }catch (Exception e){

        }
    }
}
