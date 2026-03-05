package Collection;

import java.util.Arrays;

public class ArraySorting1 {
    public static void main(String args[]){
        Integer[] a = {6,1,9,4,0};
        Arrays.sort(a,(Integer v1, Integer v2) -> v1-v2);
        for(int v:a){
            System.out.println(v);
        }
    }
}
