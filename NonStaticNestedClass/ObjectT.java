package NonStaticNestedClass;

public class ObjectT {
    public static void main(String args[]){
        OuterClassTest obj = new OuterClassTest();
        OuterClassTest.InnerClass obj1 = obj.new InnerClass();
        obj1.print();
    }
}
