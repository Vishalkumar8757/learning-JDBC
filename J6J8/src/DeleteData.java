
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
public class DeleteData {
     public static void main(String[] args) {
        try {
            //step1: register the driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            //step2: Create the connection
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/march5db", "root", "Vishalkumar@8757");
            System.out.println("Database connection success");
            //step3: Write SQL Query
            String sql = "delete from student where sid=?";
            //step4: Create an Object of PreparedStatement
            PreparedStatement pst = conn.prepareStatement(sql);
            int sid;
            sid = 101;
         
           
              pst.setInt(1, sid);
            //step5: call executeUpdate()
            int r=pst.executeUpdate();
            //step6: close the connection
            conn.close();
            if(r>0){
                System.out.println("Student deleted success");
            }else{
                System.out.println("Student Not Deleted ");
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Insertdata.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(Insertdata.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}