package Collection;

import java.util.PriorityQueue;

public class MaxPriorityQueue {
    public static void main(String args[]){
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>((Integer a, Integer b) -> b-a);
        priorityQueue.add(5);
        priorityQueue.add(1);
        priorityQueue.add(8);
        priorityQueue.add(0);

        priorityQueue.forEach((Integer val) -> System.out.println(val));

        while (!priorityQueue.isEmpty()){
            int val = priorityQueue.poll();
            System.out.println("Value: "+ val);
        }
    }
}
