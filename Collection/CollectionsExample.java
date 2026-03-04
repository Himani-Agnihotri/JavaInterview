package Collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionsExample {

    public static void main(String args[]){
        List<Integer> values = new ArrayList<>();
        values.add(1);
        values.add(3);
        values.add(2);

        System.out.println("Maximum Value: "+ Collections.max(values));
        System.out.println("Minimum Value: "+ Collections.min(values));
        Collections.sort(values);
        values.forEach(x-> System.out.println(x));
    }
}
