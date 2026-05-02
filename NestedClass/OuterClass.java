package NestedClass;

public class OuterClass {
    int instanceVariable = 10;
    static int classVariable = 20;

    private static class NestedClass{
        public void print(){
            System.out.println(classVariable);
        }
    }
    public void display(){
        NestedClass nestedClass = new NestedClass();
        nestedClass.print();
    }
}
