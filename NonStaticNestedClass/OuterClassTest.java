package NonStaticNestedClass;

public class OuterClassTest {
    int instanceVariable = 10;
    static int classVariable = 20;

    class InnerClass{
        public void print(){
            System.out.println(instanceVariable+classVariable);
        }
    }
}
