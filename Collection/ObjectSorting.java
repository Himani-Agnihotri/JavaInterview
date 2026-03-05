package Collection;

import java.util.Arrays;

public class ObjectSorting {
    public static void main(String args[]){
        Car[] arr = new Car[3];
        arr[0] = new Car("Tiago","Tata");
        arr[1] = new Car("Swift","Maruti");
        arr[2] = new Car("BMW","Mercedes");

        Arrays.sort(arr);
    }
}
