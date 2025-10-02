package MinPriorityQueue;

import java.util.PriorityQueue;

public class MinPriorityQueue {
    public static void main(String args[]){
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        priorityQueue.add(4);
        priorityQueue.add(0);
        priorityQueue.add(1);
        priorityQueue.forEach(x-> System.out.println(x));
        while(!priorityQueue.isEmpty()){
            System.out.println(priorityQueue.poll());
        }
    }
}
