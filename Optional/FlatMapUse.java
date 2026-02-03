package Optional;

import java.util.Optional;

public class FlatMapUse {
    public static void main(String args[]){
        Optional<String> opt = Optional.of("Java");
        Optional<Optional<String>> result = opt.map(x -> Optional.of("Lead"));
        Optional<String> flatMapUse = opt.flatMap(x-> Optional.of("Lead"));
        System.out.println(flatMapUse.get());
        System.out.println(result.get());
    }
}
