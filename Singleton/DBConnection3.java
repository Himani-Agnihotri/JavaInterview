package Singleton;

public class DBConnection3 {
    private static volatile DBConnection3 conObj;

    private DBConnection3(){
    }

    public static DBConnection3 getInstance(){
        if(conObj == null){
            synchronized (DBConnection3.class){
                if(conObj == null){
                    conObj = new DBConnection3();
                    return conObj;
                }
            }
        }
        return conObj;
    }
}
