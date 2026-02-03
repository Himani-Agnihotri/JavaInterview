package Optional;

import java.util.Optional;

public class IfPresentOrElse {
    public static void main(String args[]){
        Optional<String> opt1 = Optional.of("Java");
        Optional<String> opt2 = Optional.empty();

        opt1.ifPresent(x -> System.out.println(x));
        opt2.ifPresent(y -> System.out.println(y));

        opt1.ifPresentOrElse(x -> System.out.println(x), () -> System.out.println("No value"));
        opt2.ifPresentOrElse(x -> System.out.println(x), () -> System.out.println("No value"));
    }
}
