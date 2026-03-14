package MultithreadingLec2;

public class JoinExample {
    public static void main(String args[]){
        SharedRes sharedRes = new SharedRes();
        System.out.println("Main Thread Started");

        Thread t1 = new Thread(()->{
           System.out.println("Thread 1 calling produce method");
           sharedRes.produceItem();
        });

        t1.start();
        System.out.println("Main Thread Waiting");
        try{
            t1.join();
        }catch (Exception exception){

        }

        System.out.println("Main Thread Finished");

    }
}
