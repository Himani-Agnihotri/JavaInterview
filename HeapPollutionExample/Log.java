package HeapPollutionExample;

import java.util.ArrayList;
import java.util.List;

public class Log {

    @SafeVarargs
    public static void printLogValues(List<Integer>... logNumbersList){
        Object[] objectsList = logNumbersList;

        List<String> stringValuesList = new ArrayList<>();
        stringValuesList.add("Hello");
        objectsList[0] = stringValuesList;

    }
}
