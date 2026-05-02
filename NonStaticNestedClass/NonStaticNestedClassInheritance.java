package NonStaticNestedClass;

public class NonStaticNestedClassInheritance extends NonStaticNestedClass.InnerClass{

    NonStaticNestedClassInheritance(){
        new NonStaticNestedClass().super();
    }

    public void dispaly1(){
        display();
    }
}
