package StampedLock;

import java.util.concurrent.locks.StampedLock;

public class SharedResourceOne {

    boolean isAvailable = false;

    StampedLock lock = new StampedLock();

    public void producer(){
        long stamp = lock.readLock();
        try{
            isAvailable = true;
            System.out.println("Read Lock Acquired By: "+ Thread.currentThread().getName() + " "+ System.currentTimeMillis());
            Thread.sleep(6000);
        }catch (Exception e){
        }finally {
             lock.unlockRead(stamp);
            System.out.println("Read Lock Released By: "+ Thread.currentThread().getName()+ " "+ System.currentTimeMillis());
        }
    }

    public void consume(){
        long stamp = lock.writeLock();
        try{
            System.out.println("Write Lock Acquired By: "+ Thread.currentThread().getName()+ " "+ System.currentTimeMillis());
            isAvailable = false;
        }catch (Exception exception){

        }finally {
            lock.unlockWrite(stamp);
            System.out.println("Write Lock Released By: "+ Thread.currentThread().getName()+ " "+ System.currentTimeMillis());
        }
    }
}
