package UnitFive;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class FetchData {
    public static void main(String[] args) {
        try{
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            String sql = "SELECT * FROM student";

            ResultSet rs = stmt.executeQuery(sql);

            while(rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");

                System.out.println(id);
                System.out.println(name);
                System.out.println(age);
            }
            conn.close();
            rs.close();
            stmt.close();


        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
