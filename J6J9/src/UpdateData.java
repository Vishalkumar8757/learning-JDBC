import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

/**
 *
 * @author Cybrom
 */
public class UpdateData {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
         //  step1: Register the Driver
        Class.forName("com.mysql.jdbc.Driver");
        //Step2: Create a Connection
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/june9", "root", "Vishalkumar@8757");
        Scanner sk = new Scanner(System.in);
        System.out.println("Enter Name : ");
        String name = sk.nextLine();
        System.out.println("Enter Enrollment No : ");
        String enroll = sk.nextLine();
        System.out.println("Enter Student ID : ");
        int sid = sk.nextInt();
        System.out.println("Enter P Marks  : ");
        int p = sk.nextInt();
        System.out.println("Enter C Marks  : ");
        int c = sk.nextInt();
        System.out.println("Enter M Marks  : ");
        int m = sk.nextInt();
        System.out.println("Enter H Marks  : ");
        int h = sk.nextInt();
        System.out.println("Enter E Marks  : ");
        int e = sk.nextInt();

        int total = p + c + m + h + e;
        float per = total / 5.0f;
//Step3: Write SQL Query
        String sql = "update student set name='"+name+"',enroll='"+enroll+"',p='"+p+"',c='"+c+"',m='"+m+"',h='"+h+"', e='"+e+"',total='"+total+"',per='"+per+"'  where sid='"+sid+"'";
//Step4: Create Object of Statement/PreparedStatement
        Statement stmt = conn.createStatement();
//Step5: call executeUpdate() or executeQuery()
        int r = stmt.executeUpdate(sql);
        if (r > 0) {
            System.out.println("Data Update Success in database");
        } else {
            System.out.println("Data Not Update");
        }
//step6: close the connection
        conn.close();
    }
    }