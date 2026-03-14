package MultithreadingLec2;

public class SharedRes {

    boolean isAvailable = false;

    public synchronized void produceItem(){
        System.out.println("Lock Acquired");
        isAvailable=true;
        try {
            Thread.sleep(8000);
        }catch (Exception exception){

        }
        System.out.println("Lock Released");
    }
}
