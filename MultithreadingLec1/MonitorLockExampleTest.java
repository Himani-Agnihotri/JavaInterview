package MultithreadingLec1;

public class MonitorLockExampleTest {
    public static void main(String args[]){
        MonitorLockExample example = new MonitorLockExample();

        Thread t1 = new Thread(() -> example.task1());
        Thread t2 = new Thread(() -> example.task2());
        Thread t3 = new Thread(() -> example.task3());

        t1.start();
        t2.start();
        t3.start();
    }
}
