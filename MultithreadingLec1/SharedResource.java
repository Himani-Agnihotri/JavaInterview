package MultithreadingLec1;

public class SharedResource {

    boolean itemAvailable = false;

    public synchronized void consumeItem(){
        while (!itemAvailable){
            try{
                System.out.println("Waiting for item to be available");
                wait();
            }catch (Exception exception){

            }
        }
        itemAvailable=false;
        System.out.println("Item Consumed By: "+ Thread.currentThread().getName());
    }

    public synchronized void addItem(){
        itemAvailable=true;
        System.out.println("Item Added By: "+ Thread.currentThread().getName());
        notifyAll();
    }
}
