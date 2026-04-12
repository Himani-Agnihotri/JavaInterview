package ReflectionEx3;

import java.lang.reflect.Field;

public class MainAnimalEx {
    public static void main(String args[]){
        Class animalClass = Animal.class;
        Field[] fields = animalClass.getFields();
        for(Field field : fields){
            System.out.println("Field Name: "+ field.getName());
            System.out.println("Field Type: "+ field.getType());
            System.out.println("Field Modifiers: "+ field.getModifiers());
        }
        System.out.println("************************************");
        Field[] allfields = animalClass.getDeclaredFields();
        for(Field field : allfields){
            System.out.println("Field Name: "+ field.getName());
            System.out.println("Field Type: "+ field.getType());
            System.out.println("Field Modifiers: "+ field.getModifiers());
        }

    }
}
