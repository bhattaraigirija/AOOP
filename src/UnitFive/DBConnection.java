package UnitFive;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static String url = "jdbc:mysql://localhost:3306/bca6th";
    public static String user = "root";
    public static String password = "";

    public static Connection getConnection() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(url, user, password);
        }catch (Exception e){
            e.printStackTrace();
        }
        return conn;
    }

}
