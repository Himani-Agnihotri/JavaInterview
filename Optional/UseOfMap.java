package Optional;

import java.util.Optional;
import java.util.stream.Collectors;

public class UseOfMap {

    public static void main(String args[]) {
        Optional<String> opt = Optional.of("Java");
        Optional<Integer> res =  opt.map(String::length);
        System.out.println(res.stream().collect(Collectors.toUnmodifiableList()));
        res.ifPresent(value -> System.out.println(value));
    }

}
