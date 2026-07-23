import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger; 
public class InsertData {

    public static void main(String[] args) {
        try {
            //step1: register the driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            //step2: Create the connection
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/emp", "root", "Vishalkumar@8757");
            System.out.println("Database connection success");
            //step3: Write SQL Query
            String sql = "insert into employ values(?,?,?,?,?,?)";
            //step4: Create an Object of PreparedStatement
            PreparedStatement pst = conn.prepareStatement(sql);
            int empno,deptno,comm ;
            String name, job;
            float sal;
            empno = 118;
            name = "vishal";
            sal = 500000.0f;
            job = "java Developer";
            deptno = 40;
            comm = 100;
            
            empno = 118;
            pst.setInt(1, empno);
            pst.setString(2, name);
            pst.setFloat(3, sal);
            pst.setString(4, job);
            pst.setInt(5, deptno);
            pst.setInt(6, comm);
            

            //step5: call executeUpdate()
            int r=pst.executeUpdate();
            //step6: close the connection
            conn.close();
            if(r>0){
                System.out.println("Employee added successfully");
            }else{
                System.out.println("Employee Not Added");
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(InsertData.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(InsertData.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}