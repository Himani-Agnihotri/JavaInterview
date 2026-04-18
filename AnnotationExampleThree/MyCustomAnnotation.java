package AnnotationExampleThree;

public @interface MyCustomAnnotation {
    String name() default "hello";
}
