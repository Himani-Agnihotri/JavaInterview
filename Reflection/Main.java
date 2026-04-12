package Reflection;

import java.lang.reflect.Method;

public class Main {
    public static void main(String args[]){
        Class eagleClass = Eagle.class;
        Method method[] = eagleClass.getMethods();

        System.out.println(eagleClass.getName());
        System.out.println(eagleClass.getModifiers());

        for(Method methods: method){
            System.out.println("Method Name: "+ methods.getName());
            System.out.println("Method Return Type: "+ methods.getReturnType());
            System.out.println("Class Name: "+ methods.getDeclaringClass());
        }
        System.out.println();
        Method method1[] = eagleClass.getDeclaredMethods();
        for(Method methods: method1){
            System.out.println("Method Name: "+ methods.getName());
            System.out.println();
        }

    }
}
