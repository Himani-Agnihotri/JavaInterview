package Optional;

import java.util.Optional;

public class UseOfGetOrElseGet {
    public static void main(String args[]) {

        Optional<String> opt = Optional.of("Java");

        //Optional<String> opt = Optional.empty();
        String res1 = opt.orElse(expensiveMethod());
        String res2 = opt.orElseGet(() -> expensiveMethod());

        System.out.println(res1);
        System.out.println(res2);
    }

    static String expensiveMethod() {
        System.out.println("expensive method called");
        return "Default";
    }

}
