import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
public class Insertdata {

    public static void main(String[] args) {
        try {
            //step1: register the driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            //step2: Create the connection
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/march5db", "root", "Vishalkumar@8757");
            System.out.println("Database connection success");
            //step3: Write SQL Query
            String sql = "insert into student values(?,?,?,?,?,?,?,?,?,?)";
            //step4: Create an Object of PreparedStatement
            PreparedStatement pst = conn.prepareStatement(sql);
            int sid, p, c, m, h, e, total;
            String name, enroll;
            float per;
            name = "kartik";
            enroll = "0123cs9";
            p = 68;
            c = 87;
            m = 56;
            h = 76;
            e = 55;
            total = p + c + h + e + m;
            per = total / 5.0f;
            sid = 112;
            pst.setInt(1, sid);
            pst.setString(2, name);
            pst.setString(3, enroll);
            pst.setInt(4, p);
            pst.setInt(5, c);
            pst.setInt(6, m);
            pst.setInt(7, h);
            pst.setInt(8, e);
            pst.setInt(9, total);
            pst.setFloat(10, per);

            //step5: call executeUpdate()
            int r=pst.executeUpdate();
            //step6: close the connection
            conn.close();
            if(r>0){
                System.out.println("Student added success");
            }else{
                System.out.println("Student Not Added");
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Insertdata.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(Insertdata.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}