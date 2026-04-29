package Singleton;

public class DBConnection4 {
    private DBConnection4(){
    }

    private static class DBConnectionHelper{
        private static final DBConnection4 INSTANCE_OBJ = new DBConnection4();
    }

    public static DBConnection4 getInstance(){
        return DBConnectionHelper.INSTANCE_OBJ;
    }
}
