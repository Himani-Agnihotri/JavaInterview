package Collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorExample {
    public static void main(String args[]){

        List<Integer> arrList = new ArrayList<>();
        arrList.add(1);
        arrList.add(2);
        arrList.add(3);

        Iterator<Integer> iterator = arrList.iterator();
        while (iterator.hasNext()){
            int val = iterator.next();
            if(val==2)
                iterator.remove();
        }

        for(int val: arrList){
            System.out.println(val);
        }

        arrList.forEach(x-> System.out.println(x));
    }
}
