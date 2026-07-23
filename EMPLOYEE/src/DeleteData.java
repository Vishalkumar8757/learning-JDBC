  
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

 
public class DeleteData {
     public static void main(String[] args) {
        try {
            //step1: register the driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            //step2: Create the connection
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/emp", "root", "Vishalkumar@8757");
            System.out.println("Database connection success");
            //step3: Write SQL Query
            String sql = "delete from employ where empno=?";
            //step4: Create an Object of PreparedStatement
            PreparedStatement pst = conn.prepareStatement(sql);
            int empno;
            empno = 116;
         
           
              pst.setInt(1, empno);
            //step5: call executeUpdate()
            int r=pst.executeUpdate();
            //step6: close the connection
            conn.close();
            if(r>0){
                System.out.println("Employee deleted success");
            }else{
                System.out.println("Employee Not Deleted ");
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(InsertData.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(InsertData.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}