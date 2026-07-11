package UnitFive;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DeleteStudent {
    public static void main(String[] args) {
        try{
            Connection conn = DBConnection.getConnection();
            String sql = "DELETE FROM student WHERE stu_id=?";

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1,1);
            stmt.executeUpdate();

            conn.close();
            stmt.close();

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
