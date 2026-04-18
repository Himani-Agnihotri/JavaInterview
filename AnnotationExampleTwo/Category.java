package AnnotationExampleTwo;

import java.lang.annotation.*;

@Repeatable(Categories.class)
public @interface Category {
    String name();
}

