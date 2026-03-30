package OptimisticStampedLock;

import java.util.concurrent.locks.StampedLock;

public class MainTwo {
    public static void main(String args[]){

        SharedResourceTwo resourceTwo = new SharedResourceTwo();

        Thread t1 = new Thread(()->{
            resourceTwo.producer();
        });

        Thread t2 = new Thread(()->{
            resourceTwo.consume();
        });

        Thread t3 = new Thread(()->{
            resourceTwo.producer();
        });

        t1.start();
        t2.start();
        t3.start();

    }
}
