package Singleton;

public class DBConnection1 {
    private static DBConnection1 conObj = null;

    private DBConnection1(){
    }

    public static DBConnection1 getInstance(){
        if(conObj == null){
            return conObj = new DBConnection1();
        }
        return conObj;
    }
}
