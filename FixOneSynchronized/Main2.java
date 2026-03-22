package FixOneSynchronized;

public class Main2 {
    public static void main(String args[]){
        Synchronized resource = new Synchronized();

        Thread t1 = new Thread(()->{
           for(int i=0;i<200;i++){
               resource.increment();
           }
        });

        Thread t2 = new Thread(()->{
            for(int i=0;i<200;i++){
                resource.increment();
            }
        });

        t1.start();
        t2.start();

        try{
            t1.join();
            t2.join();
        }catch (Exception exception){

        }

        System.out.println(resource.getCounter());

    }
}
