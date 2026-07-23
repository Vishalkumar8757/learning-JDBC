import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

/**
 *
 * @author Cybrom
 */
public class DeleteData {
 public static void main(String[] args) throws ClassNotFoundException, SQLException {
         //  step1: Register the Driver
        Class.forName("com.mysql.jdbc.Driver");
        //Step2: Create a Connection
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/june9", "root", "Vishalkumar@8757");
        Scanner sk = new Scanner(System.in);
     
        System.out.println("Enter Student ID : ");
        int sid = sk.nextInt();
     
//Step3: Write SQL Query
        String sql = "delete from student where sid='"+sid+"'";
//Step4: Create Object of Statement/PreparedStatement
        Statement stmt = conn.createStatement();
//Step5: call executeUpdate() or executeQuery()
        int r = stmt.executeUpdate(sql);
        if (r > 0) {
            System.out.println("Data Delete Success in database");
        } else {
            System.out.println("Data Not Deleted ");
        }
//step6: close the connection
        conn.close();
    }
}
