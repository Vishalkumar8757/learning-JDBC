import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

/**
 *
 * @author Cybrom
 */
public class FindAll {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
         //  step1: Register the Driver
        Class.forName("com.mysql.jdbc.Driver");
        //Step2: Create a Connection
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/june9", "root", "Vishalkumar@8757");
//Step3: Write SQL Query
        String sql = "select * from student";
//Step4: Create Object of Statement/PreparedStatement
        Statement stmt = conn.createStatement();
//Step5: call executeUpdate() or executeQuery()
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            System.out.println("  "+rs.getInt("sid")+"  "+rs.getString("name")+"  "+rs.getString("enroll")+"  "+rs.getInt("p")+" "+rs.getInt("c")+" "+rs.getInt("m")+" "+rs.getInt("h")+" "+rs.getInt("e")+" "+rs.getInt("total")+" "+rs.getFloat("per"));
        }
        conn.close();
     }
    }