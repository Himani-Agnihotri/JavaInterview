package CustomExceptionHandling;

public class MainExample1 {
    public static void main(String args[]){
       try{
           method1();
       }catch (MyCustomException e){

       }
    }

    public static void method1() throws MyCustomException{
        throw new MyCustomException("some issue arise");
    }
}
