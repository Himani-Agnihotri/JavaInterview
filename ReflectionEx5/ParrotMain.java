package ReflectionEx5;

import java.lang.reflect.Constructor;

public class ParrotMain {
    public static void main(String args[]) throws Exception{
        Class parrotClass = Parrot.class;
        Constructor[] constructors = parrotClass.getDeclaredConstructors();
        for(Constructor constructor:constructors){
            System.out.println("Modifier: "+constructor.getModifiers());
            constructor.setAccessible(true);
            Parrot parrot = (Parrot) constructor.newInstance();
            parrot.fly();
        }
    }
}
