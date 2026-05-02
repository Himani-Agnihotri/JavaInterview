package NonStaticNestedClass;

public class OuterClassInheritanceMain {
    public static void main(String args[]){
        OuterClassInheritance obj = new OuterClassInheritance();
        OuterClassInheritance.InnerClass2 innerClassObj = obj.new InnerClass2();
        innerClassObj.display();
    }
}
