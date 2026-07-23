 

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class InsertData {

    public static void main(String[] args) throws ClassNotFoundException, SQLException {

        // Step1: Register Driver
        Class.forName("com.mysql.jdbc.Driver");

        // Step2: Create Connection
        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/june9",
                "root",
                "Vishalkumar@8757"
        );

        Scanner sk = new Scanner(System.in);

        System.out.println("Enter Student ID : ");
        int sid = sk.nextInt();
        sk.nextLine();

        System.out.println("Enter Name : ");
        String name = sk.nextLine();

        System.out.println("Enter Enrollment No : ");
        String enroll = sk.nextLine();

        System.out.println("Enter P Marks : ");
        int p = sk.nextInt();

        System.out.println("Enter C Marks : ");
        int c = sk.nextInt();

        System.out.println("Enter M Marks : ");
        int m = sk.nextInt();

        System.out.println("Enter H Marks : ");
        int h = sk.nextInt();

        System.out.println("Enter E Marks : ");
        int e = sk.nextInt();

        int total = p + c + m + h + e;
        float per = total / 5.0f;

        // Step3: SQL Insert Query
        String sql = "insert into student values("
                + sid + ",'"
                + name + "','"
                + enroll + "',"
                + p + ","
                + c + ","
                + m + ","
                + h + ","
                + e + ","
                + total + ","
                + per + ")";

        // Step4: Create Statement Object
        Statement stmt = conn.createStatement();

        // Step5: Execute Query
        int r = stmt.executeUpdate(sql);

        if (r > 0) {
            System.out.println("Data Inserted Successfully");
        } else {
            System.out.println("Data Not Inserted");
        }

        // Step6: Close Connection
        conn.close();
    }
}