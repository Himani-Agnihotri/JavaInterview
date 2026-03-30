package Reentrant;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.ReentrantLock;

public class SharedResource {
    boolean isAvailable = false;

    public void producer(ReentrantLock lock){
        try{
            System.out.println("Lock Acquired By: "+ Thread.currentThread().getName() + System.currentTimeMillis());
            isAvailable = true;
            lock.lock();
        }catch (Exception e){

        }finally {
            lock.unlock();
            System.out.println("Lock Released By: "+ Thread.currentThread().getName() + System.currentTimeMillis());
        }
    }
}
