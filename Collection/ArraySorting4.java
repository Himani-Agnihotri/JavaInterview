package Collection;

import java.util.Arrays;

public class ArraySorting4 {
    public static void main(String args[]){
        Car[] arr = new Car[3];
        arr[0] = new Car("Tiago","Tata");
        arr[1] = new Car("Swift","Maruti");
        arr[2] = new Car("BMW","Mercedes");

        Arrays.sort(arr,(Car obj1, Car obj2) -> obj2.carName.compareTo(obj1.carName));

        for(Car car : arr){
            System.out.println("CarName: "+ car.carName + "CarType: "+ car.carType);
        }
    }
}
