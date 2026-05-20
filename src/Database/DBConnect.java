package Database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect {
    static Connection cnt;
    public static Connection getConnection(){
        try{
            cnt = DriverManager.getConnection("jdbc:mysql://localhost:3306/banking", "root", "Anhdoo#1004");
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return cnt;
    }
}
