package MultithreadingLec2;

import java.util.LinkedList;
import java.util.Queue;

public class SharedResource {
    private Queue<Integer> sharedBuffer;
    private int bufferSize;

    public SharedResource(int bufferSize){
        sharedBuffer = new LinkedList<>();
        this.bufferSize = bufferSize;
    }

    public synchronized void produce(int item) throws Exception {
        while (sharedBuffer.size()==bufferSize){
            System.out.println("Queue is full, wait for consumer to consume items");
            wait();
        }
        sharedBuffer.add(item);
        System.out.println("Added item, notify consumer to consume it");
        notify();
    }

    public synchronized int consume() throws Exception {
        while(sharedBuffer.isEmpty()){
            System.out.println("Buffer is empty, wait for producer to produce items");
            wait();
        }

        int item = sharedBuffer.poll();
        System.out.println("Consumed: "+ item);
        notify();
        return item;
    }
}
