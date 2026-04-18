package CustomAnnotationExample2;

public class MainExample {
    public static void main(String args[]){
        System.out.println(new ChildClass().getClass().getAnnotation(CustomAnnotationWithInheritance.class));
    }
}
