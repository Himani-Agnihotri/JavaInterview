package Optional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class OptionalStream {
    public static void main(String args[]){
        List<Optional<String>> optList = List.of(Optional.of("Himani"), Optional.empty(), Optional.of("Agnihotri"));
        List<String> result = optList.stream().flatMap(opt ->{
            if(opt.isPresent()){
                return Stream.of(opt.get());
            }
            else{
                return Stream.empty();
            }
        }).toList();

        System.out.println(result);
    }

}
