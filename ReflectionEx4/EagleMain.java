package ReflectionEx4;

import java.lang.reflect.Field;

public class EagleMain {
    public static void main(String args[]) throws Exception{
        Class eagleClass = EagleExample.class;
        EagleExample example = new EagleExample();

        Field field = eagleClass.getDeclaredField("breed");
        field.set(example,"EagleBreed");
        System.out.println(example.breed);

        Field fieldex = eagleClass.getDeclaredField("canSwim");
        fieldex.setAccessible(true);
        fieldex.set(example,false);
        if(fieldex.getBoolean(example)){
            System.out.println("Value is set to true");
        }else{
            System.out.println("Value is set to false");
        }
    }
}
