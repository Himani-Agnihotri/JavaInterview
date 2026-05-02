package NonStaticNestedClass;

public class OuterClassInheritance {
    int instanceVariable = 1;
    static int classVariable = 2;

    class InnerClass1{
        int innerClass1 = 3;
    }

    class InnerClass2 extends InnerClass1{
        int innerClass2 = 4;
        void display(){
            System.out.println(innerClass1+innerClass2+instanceVariable+classVariable);
        }
    }
}
