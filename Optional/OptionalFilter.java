package Optional;

import java.util.Optional;

public class OptionalFilter {
    public static void main(String args[]){
        Optional<String> result1 = Optional.of("Java");
        Optional<String> result2 = Optional.of("TeamLead");
        Optional<String> result3 = result1.filter(x->x.length()>5);
        System.out.println(result3);
        Optional<String> result4 = result2.filter(x->x.length()>5);
        System.out.println(result4.get());
    }
}
