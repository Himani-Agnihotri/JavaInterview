package Optional;

import java.util.Optional;

public class IsPresentIsEmpty {

    public static void main(String args[]){

        Optional<String> opt1 = Optional.of("Java");
        System.out.println(opt1.isPresent());
        System.out.println(opt1.isEmpty());
        Optional<String> opt2 = Optional.empty();
        System.out.println(opt2.isPresent());
        System.out.println(opt2.isEmpty());

    }

}
