package Collection;

import java.util.PriorityQueue;

public class MinPriorityQueue {
    public static void main(String args[]){
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        priorityQueue.add(5);
        priorityQueue.add(2);
        priorityQueue.add(8);
        priorityQueue.add(1);

        priorityQueue.forEach(x-> System.out.println(x));

        while (!priorityQueue.isEmpty()){
            int val = priorityQueue.poll();
            System.out.println(val);
        }
    }
}
