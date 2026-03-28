package ThreadPoolExecutor;

import java.util.concurrent.*;

public class ThreadPoolExecutorEx {
    public static void main(String args[]){
        ThreadPoolExecutor executor = new ThreadPoolExecutor(2,4,10, TimeUnit.MINUTES, new ArrayBlockingQueue<>(2),
                new CustomThreadFactory(), new CustomRejectHandler() );
        for(int i=1;i<=7;i++){
            executor.submit(()->{
               try{
                  Thread.sleep(5000);
               }catch (Exception ex){

               }
               System.out.println("Task processed by: "+ Thread.currentThread().getName());
            });
        }
    }
}

class CustomThreadFactory implements ThreadFactory{


    @Override
    public Thread newThread(Runnable r) {
        Thread th = new Thread(r);
        th.setDaemon(false);
        th.setPriority(Thread.NORM_PRIORITY);
        return th;
    }
}

class CustomRejectHandler implements RejectedExecutionHandler{

    @Override
    public void rejectedExecution(Runnable r, java.util.concurrent.ThreadPoolExecutor executor) {
        System.out.println("Task Rejected: "+r.toString());
    }
}