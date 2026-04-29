package Singleton;

public class SingletonExample1 {
    public static void main(String args[]){
        DBConnection connection = DBConnection.getInstance();
    }
}
