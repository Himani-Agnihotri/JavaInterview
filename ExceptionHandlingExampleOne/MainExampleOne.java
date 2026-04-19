package ExceptionHandlingExampleOne;

public class MainExampleOne {
    public static void main(String args[]){
        MainExampleOne exampleOne = new MainExampleOne();
        exampleOne.method1();
    }
    private void method1(){
        method2();
    }
    private void method2(){
        method3();
    }
    private void method3(){
        int b = 5/0;
    }

}
