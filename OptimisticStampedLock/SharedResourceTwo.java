package OptimisticStampedLock;

import java.util.concurrent.locks.StampedLock;

public class SharedResourceTwo {

   int a = 10;

    StampedLock lock = new StampedLock();

    public void producer(){
        long stamp = lock.tryOptimisticRead();
        try{
            System.out.println("Read Lock Acquired By: "+ Thread.currentThread().getName() + " "+ System.currentTimeMillis());
            Thread.sleep(6000);
        }catch (Exception e){
        }finally {
            if (lock.validate(stamp)) {
                lock.unlockRead(stamp);
                System.out.println("Read Lock Released By: "+ Thread.currentThread().getName()+ " "+ System.currentTimeMillis());
            }else{
                a=10;
                System.out.println("Rollback" + " "+ System.currentTimeMillis());
                System.out.println("Value of a: "+ a);
            }
        }
    }

    public void consume(){
        long stamp = lock.writeLock();
        try{
            System.out.println("Write Lock Acquired By: "+ Thread.currentThread().getName()+ " "+ System.currentTimeMillis());
            a=11;
        }catch (Exception exception){

        }finally {
            lock.unlockWrite(stamp);
            System.out.println("Write Lock Released By: "+ Thread.currentThread().getName()+ " "+ System.currentTimeMillis());
        }
    }

}
