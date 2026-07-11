package UnitFive;

import java.sql.Connection;
import java.sql.Statement;

public class UpdateStudent {
    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();

            String sql = "UPDATE student SET name='gita' ,age=22 WHERE id=1";
            stmt.executeUpdate(sql);
            System.out.println("Data updated successfully");

            stmt.close();
            conn.close();

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
