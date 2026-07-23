  import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

 
public class FindByEmpno {
    public static void main(String[] args) {
       
        try {
            //step1: Register
            Class.forName("com.mysql.cj.jdbc.Driver");
            //step2: Create the Connection
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/emp", "root", "Vishalkumar@8757");
            //step3: Write SQL Query
            String sql="select * from employ where empno=?";
            int empno = 118;
           
            //step4: Create an Object of PreparedStatement
            PreparedStatement pst=con.prepareStatement(sql);
            pst.setInt(1, empno);
            //step5: call executeQuery()
            ResultSet rs=pst.executeQuery();
            while(rs.next()){
                 System.out.println(" EMPNO : "+rs.getInt("empno")+"  \t NAME : "+rs.getString("name")+"\t SAL "+rs.getFloat("sal")+"\t JOB : "+rs.getString("job")+"\t DEPTNO: "+rs.getInt("deptno")+"\t COMM : "+rs.getInt("comm"));
            }
            //step6: close the connection
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(FindAll.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(FindAll.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
