package AnonymousInnerClass;

public class Test {
    public static void main(String args[]){
        Car carObj = new Car(){
            @Override
            public void pressBrake(){
                System.out.println("Audi");
            }
        };
        carObj.pressBrake();
    }
}
