package UnitFive;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class InsertUsingPreparedStatement {
    public static void main(String[] args ){
        try{
            Connection conn = DBConnection.getConnection();
            String sql = "INSERT INTO student(stu_id,name,age) VALUES(?,?,?)";

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1,2);
            stmt.setString(2,"ram");
            stmt.setInt(3,30);

            stmt.executeUpdate();
            System.out.println("Student inserted successfully.");

            conn.close();
            stmt.close();

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
