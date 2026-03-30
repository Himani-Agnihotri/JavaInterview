package ReadWriteLock;

import java.util.concurrent.locks.ReadWriteLock;

public class SharedResource1 {
    boolean isAvailable = false;

    public void producer(ReadWriteLock lock){
        try{
            lock.readLock().lock();
            isAvailable = true;
            System.out.println("Read Lock Acquired By: "+ Thread.currentThread().getName());
            Thread.sleep(8000);
        }catch (InterruptedException e) {
            throw new RuntimeException(e);
        }finally {
            lock.readLock().unlock();
            System.out.println("Read Lock Released By: "+ Thread.currentThread().getName());
        }
    }

    public void consume(ReadWriteLock lock){
        try{
            lock.writeLock().lock();
            isAvailable = false;
            System.out.println("Write Lock Acquired By: "+ Thread.currentThread().getName() + " " + System.currentTimeMillis());
        }catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
            lock.writeLock().unlock();
            System.out.println("Write Lock Released By: "+ Thread.currentThread().getName()+ " " +  System.currentTimeMillis());
        }
    }
}
