package SemaphoreLock;

public class SemaphoreMain {
    public static void main(String args[]){
        SemaphoreSharedResource resource = new SemaphoreSharedResource();

        Thread t1 = new Thread(resource::producer);

        Thread t2 = new Thread(resource::producer);

        Thread t3 = new Thread(resource::producer);

        t1.start();
        t2.start();
        t3.start();

    }
}
