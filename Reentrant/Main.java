package Reentrant;

import java.util.concurrent.locks.ReentrantLock;

public class Main {
    public static void main(String args[]){
        ReentrantLock lock1 = new ReentrantLock();

        SharedResource resource1 = new SharedResource();
        Thread t1 = new Thread(()->{
            resource1.producer(lock1);
        });

        ReentrantLock lock2 = new ReentrantLock();

        SharedResource resource2 = new SharedResource();
        Thread t2 = new Thread(()->{
            resource2.producer(lock2);
        });

        t1.start();
        t2.start();
    }
}
