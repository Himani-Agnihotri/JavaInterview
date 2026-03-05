package Collection;

import java.util.Arrays;

public class ArraySorting2 {
    public static void main(String args[]){
        Integer[] a = {3,9,0,1,2};
        Arrays.sort(a,(Integer a1, Integer a2) -> a2-a1);
        for(int v : a){
            System.out.println(v);
        }
    }
}
