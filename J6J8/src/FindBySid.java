 import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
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
public class FindBySid {
    public static void main(String[] args) {
       
        try {
            //step1: Register
            Class.forName("com.mysql.cj.jdbc.Driver");
            //step2: Create the Connection
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/march5db", "root", "Vishalkumar@8757");
            //step3: Write SQL Query
            String sql="select * from student where sid=?";
            int id=106;
           
            //step4: Create an Object of PreparedStatement
            PreparedStatement pst=con.prepareStatement(sql);
            pst.setInt(1, id);
            //step5: call executeQuery()
            ResultSet rs=pst.executeQuery();
            while(rs.next()){
                System.out.println(" SID : "+rs.getInt("sid")+"  \t NAME : "+rs.getString("name")+"\t Enroll "+rs.getString("enroll")+"\t P : "+rs.getInt("p")+"\t C: "+rs.getInt("c")+"\t M : "+rs.getInt("m")+"\t "+rs.getInt("h")+"\t"+rs.getInt("e")+"\t Total : "+rs.getInt("total")+"\t Pecentage : "+rs.getFloat("per"));
            }
            //step6: close the connection
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(FindAll.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(FindAll.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
