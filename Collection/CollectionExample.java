package Collection;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class CollectionExample {
    public static void main(String args[]){
        List<Integer> values = new ArrayList<>();
        values.add(1);
        values.add(2);
        values.add(3);

        System.out.println("Size: "+ values.size());
        System.out.println("IsEmpty: "+ values.isEmpty());
        System.out.println("Contains: "+ values.contains(5));

        values.remove(1);

        values.forEach(x-> System.out.println(x));

        Stack<Integer> stackValues = new Stack<>();
        stackValues.add(4);
        stackValues.add(5);
        stackValues.add(6);

        values.addAll(stackValues);

        System.out.println("Add all test using containsAll: "+ values.containsAll(stackValues));

        values.remove(3);
        values.removeAll(stackValues);
        System.out.println("RemoveAll test: "+ values.contains(5));

        values.clear();
        System.out.println("Clear: "+ values.isEmpty());
    }
}
