package MultithreadingLec2;

public class Main {
    public static void main(String args[]){
        SharedRes sharedRes = new SharedRes();

        System.out.println("Main Thread Started");

        Thread th1 = new Thread(() ->{
            System.out.println("Calling produce");
            sharedRes.produceItem();
        });

        Thread th2 = new Thread(() ->{
            try {
                Thread.sleep(1000);
            }catch (Exception exception){

            }
            System.out.println("Calling produce");
            sharedRes.produceItem();
        });

        th1.start();
        th2.start();

        try{
           Thread.sleep(3000);
        }catch (Exception exception){

        }
        System.out.println("Thread 1 is suspended");
        //th1.suspend();
        //th1.resume();
    }
}
