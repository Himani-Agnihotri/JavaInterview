package ThreadLocalExample;

public class ThreadLocalExample1 {
    public static void main(String args[]){
        ThreadLocal<String> threadLocal = new ThreadLocal<>();
        threadLocal.set(Thread.currentThread().getName());

        Thread thread1 = new Thread(()->{
           threadLocal.set(Thread.currentThread().getName());
           System.out.println("Task1");
        });

        thread1.start();

        try{
            Thread.sleep(2000);
        }catch (Exception exception){

        }

        System.out.println(threadLocal.get());
    }
}
