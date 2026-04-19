package ExceptionHandlingExampleOne;

public class MainExample9 {
    public static void main(String args[]) throws ClassNotFoundException {
        try{
            method1();
        }catch (ClassNotFoundException exception){

        }
    }
    public static void method1() throws ClassNotFoundException {
            throw new ClassNotFoundException();
    }
}
