package UnitFive;

import java.sql.Connection;
import java.sql.Statement;

public class InsertUsingStatement {
    public static void main(String[] args){
        try{
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();

            String sql = "INSERT INTO student(stu_id,name,age) " +
                        "VALUES (1, 'ram', 22)";
            stmt.executeUpdate(sql);
            System.out.println("Student inserted successfully.");

            stmt.close();
            conn.close();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
