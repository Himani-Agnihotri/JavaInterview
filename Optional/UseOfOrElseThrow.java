package Optional;

import java.util.Optional;

public class UseOfOrElseThrow {

    public static void main(String args[]) {
        Optional<String> opt = Optional.empty();
        try{
            //opt.orElseThrow();
            opt.orElseThrow(() -> new IllegalArgumentException("Value not found"));
        }catch (Exception ex){
            System.out.println(ex);
        }

    }
}
