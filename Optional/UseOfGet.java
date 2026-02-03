package Optional;

import java.util.Optional;

public class UseOfGet {
    public static void main(String args[]) {

        Optional<String> opt = Optional.empty();

        try{
            System.out.println(opt.get());
        }catch (Exception ex){
            System.out.println(ex);
        }

        String value = opt.orElse("default");
        System.out.println(value);
    }
}
