package Collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArraySorting5 {
    public static void main(String args[]){
        List<Car> cars = new ArrayList<>();
        cars.add(new Car("Tiago","Tata"));
        cars.add(new Car("SUV","Suzuki"));

        Collections.sort(cars , new CarNameComparator());

        cars.forEach((Car obj) -> System.out.println("CarName: "+ obj.carName + "CarType: "+ obj.carType));
    }
}
