  import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

 
public class UpdateData {
     public static void main(String[] args) {
        try {
            //step1: register the driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            //step2: Create the connection
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/emp", "root", "Vishalkumar@8757");
            System.out.println("Database connection success");
            //step3: Write SQL Query
            String sql = "update employ set name=?,sal=?,job=?,deptno=?,comm=? where empno=?";
            //step4: Create an Object of PreparedStatement
            PreparedStatement pst = conn.prepareStatement(sql);
            int empno,deptno,comm;
            String name, job;
            float sal;
            name = "vishal kumar";
            sal = 50000.0f;
            job = "java developer";
            deptno = 40;
            comm = 100;
            empno = 118;
         
            pst.setString(1, name);
            pst.setFloat(2, sal);
            pst.setString(3, job);
            pst.setInt(4, deptno);
            pst.setInt(5, comm);
            pst.setInt(6, empno);
            //step5: call executeUpdate()
            int r=pst.executeUpdate();
            //step6: close the connection
            conn.close();
            if(r>0){
                System.out.println("Employee updated  success");
            }else{
                System.out.println("Employee Not Not Updated");
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(InsertData.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(InsertData.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
