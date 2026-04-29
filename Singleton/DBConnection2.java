package Singleton;

public class DBConnection2 {
    private static DBConnection2 conObj = null;

    private DBConnection2(){
    }

    synchronized public static DBConnection2 getInstance(){
        if(conObj == null){
            return conObj = new DBConnection2();
        }
        return conObj;
    }
}
