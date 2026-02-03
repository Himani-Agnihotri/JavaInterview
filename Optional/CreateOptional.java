package Optional;

import java.util.Optional;

public class CreateOptional {
    public static void main(String args[]){

        /*Optional<String> optVal1=Optional.of("Java");
        System.out.println(optVal1.isPresent());
        System.out.println(optVal1.get());

        Optional<String> optVal2=Optional.ofNullable(null);
        System.out.println(optVal2.isPresent());
        System.out.println(optVal2.get());*/

        Optional<String> optVal3=Optional.empty();
        System.out.println(optVal3.isPresent());
        System.out.println(optVal3.get());

    }
}
