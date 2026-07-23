 import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Cybrom
 */
public class UpdateData {
     public static void main(String[] args) {
        try {
            //step1: register the driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            //step2: Create the connection
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/march5db", "root", "Vishalkumar@8757");
            System.out.println("Database connection success");
            //step3: Write SQL Query
            String sql = "update student set name=?,enroll=?,p=?,c=?,m=?,h=?,e=?,total=?,per=? where sid=?";
            //step4: Create an Object of PreparedStatement
            PreparedStatement pst = conn.prepareStatement(sql);
            int sid, p, c, m, h, e, total;
            String name, enroll;
            float per;
            name = "aaaaa";
            enroll = "0123cs11";
            p =58;
            c = 77;
            m = 66;
            h = 86;
            e = 75;
            total = p + c + h + e + m;
            per = total / 5.0f;
            sid = 112;
         
            pst.setString(1, name);
            pst.setString(2, enroll);
            pst.setInt(3, p);
            pst.setInt(4, c);
            pst.setInt(5, m);
            pst.setInt(6, h);
            pst.setInt(7, e);
            pst.setInt(8, total);
            pst.setFloat(9, per);
              pst.setInt(10, sid);
            //step5: call executeUpdate()
            int r=pst.executeUpdate();
            //step6: close the connection
            conn.close();
            if(r>0){
                System.out.println("Student updated  success");
            }else{
                System.out.println("Student Not Not Updated");
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Insertdata.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(Insertdata.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
