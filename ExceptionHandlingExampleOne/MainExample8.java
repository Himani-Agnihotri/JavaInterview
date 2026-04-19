package ExceptionHandlingExampleOne;

public class MainExample8 {
    public static void main(String args[]) throws ClassNotFoundException {
        method1();
    }
    public static void method1() throws ClassNotFoundException {
        try{
            throw new ClassNotFoundException();
        }catch (ClassNotFoundException exception){
            exception.printStackTrace();
        }

    }
}
