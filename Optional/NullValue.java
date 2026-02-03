package Optional;

import java.util.Optional;

public class NullValue {
    public static void main(String args[]){

        Optional<String> opt1 = Optional.ofNullable(null);
        Optional<String> opt2 = Optional.empty();
        System.out.println(opt1.isPresent());
        System.out.println(opt2.isPresent());
        try{
            System.out.println(opt1.get());
        }catch (Exception ex){
            System.out.println(ex);
        }

        try{
            System.out.println(opt2.get());
        }catch (Exception ex){
            System.out.println(ex);
        }

    }
}
