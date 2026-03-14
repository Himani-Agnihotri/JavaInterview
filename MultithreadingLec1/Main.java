package MultithreadingLec1;

public class Main {
    public static void main(String args[]){

        SharedResource sharedResource = new SharedResource();

        Thread producerThread = new Thread(() -> {
           System.out.println("Producer Thread: "+ Thread.currentThread().getName());
           try{
               Thread.sleep(5000);
           }catch (Exception e){

           }
           sharedResource.addItem();
        });

        Thread consumerThread = new Thread(() -> {
            System.out.println("Consumer Thread: "+ Thread.currentThread().getName());
            sharedResource.consumeItem();
        });

        producerThread.start();
        consumerThread.start();
    }
}
