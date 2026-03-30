package ReadWriteLock;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class Main1 {
    public static void main(String args[]){
        SharedResource1 resource1 = new SharedResource1();
        ReadWriteLock lock = new ReentrantReadWriteLock();

        Thread t1 = new Thread(()->{
            resource1.producer(lock);
        });

        Thread t2 = new Thread(()->{
            resource1.producer(lock);
        });

        Thread t3 = new Thread(()->{
            resource1.consume(lock);
        });

        Thread t4 = new Thread(()->{
            resource1.consume(lock);
        });

        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}
