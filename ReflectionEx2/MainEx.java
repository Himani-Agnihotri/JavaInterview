package ReflectionEx2;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class MainEx {
    public static void main(String args[]) throws Exception {
        Class birdClass = Bird.class;
        Object birdObj = birdClass.newInstance();

        Method method = birdClass.getMethod("fly",int.class,boolean.class,String.class);
        method.invoke(birdObj,1,true,"will fly");
    }
}
