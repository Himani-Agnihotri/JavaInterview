package SemaphoreLock;

import java.util.concurrent.Semaphore;

public class SemaphoreSharedResource {
    boolean isAvailable = false;
    Semaphore lock = new Semaphore(2);

    public void producer(){
        try{
            lock.acquire();
            System.out.println("Lock Acquired By: "+ Thread.currentThread().getName());
            isAvailable=true;
            Thread.sleep(4000);
        }catch (Exception exception){

        }finally {
            lock.release();
        }
    }
}
