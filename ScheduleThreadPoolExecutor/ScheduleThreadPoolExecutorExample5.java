package ScheduleThreadPoolExecutor;

import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduleThreadPoolExecutorExample5 {
    public static void main(String args[]){
        ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(5);
        Future<?> futureObj = scheduledExecutorService.scheduleWithFixedDelay(()->{
            System.out.println("thread picked the task");
            try{
                Thread.sleep(6000);
            }catch (Exception e){

            }
            System.out.println("thread completed the task");
        },1,3, TimeUnit.SECONDS);

    }
}
