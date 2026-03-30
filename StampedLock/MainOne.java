package StampedLock;

import ReadWriteLock.SharedResource1;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.StampedLock;

public class MainOne {
    public static void main(String args[]){
        SharedResourceOne resource1 = new SharedResourceOne();

        Thread t1 = new Thread(resource1::producer);

        Thread t2 = new Thread(resource1::consume);

        Thread t3 = new Thread(resource1::producer);

        Thread t4 = new Thread(resource1::consume);

        t1.start();
        t2.start();
        t3.start();
        t4.start();

    }
}
