 
package com.task.dao;

import com.task.bean.StudentBean;
import com.task.utility.ConnectionPool;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

 
public class StudentDAO {

    Connection con;

    public boolean addStudent(StudentBean sb) {
        boolean b = false;
        con = ConnectionPool.connectDB();
        //step3: Write SQL Query
       
        int total = sb.getP() + sb.getC() + sb.getM()+ sb.getH() + sb.getE();
        float per = total / 5.0f;

        String sql = "insert into student values(?,?,?,?,?,?,?,?,?,?)";
        try {
            //step4: Create an Object of PreparedStatement
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, sb.getSid());
            pst.setString(2, sb.getName());
            pst.setString(3, sb.getEnroll());
            pst.setInt(4, sb.getP());
            pst.setInt(5, sb.getC());
            pst.setInt(6, sb.getM());
            pst.setInt(7, sb.getH());
            pst.setInt(8, sb.getE());
            pst.setInt(9, total);
            pst.setFloat(10, per);

            //step5: call executeUpdate
            int r = pst.executeUpdate();
            if (r > 0) {
                b = true;
            }
            //step6: close the connection
            con.close();
        } catch (SQLException ex) {
            Logger.getLogger(StudentDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return b;
    }

   public boolean updateStudent(StudentBean sb){
         boolean b = false;
        con = ConnectionPool.connectDB();
        //step3: Write SQL Query
       
        int total = sb.getP() + sb.getC() + sb.getM()+ sb.getH() + sb.getE();
        float per = total / 5.0f;

        String sql = "update student set name=?,enroll=?,p=?,c=?,m=?,h=?,e=?,total=?,per=?  where sid=?";
        try {
            //step4: Create an Object of PreparedStatement
            PreparedStatement pst = con.prepareStatement(sql);
     
            pst.setString(1, sb.getName());
            pst.setString(2, sb.getEnroll());
            pst.setInt(3, sb.getP());
            pst.setInt(4, sb.getC());
            pst.setInt(5, sb.getM());
            pst.setInt(6, sb.getH());
            pst.setInt(7, sb.getE());
            pst.setInt(8, total);
            pst.setFloat(9, per);
            pst.setInt(10, sb.getSid());
            //step5: call executeUpdate
            int r = pst.executeUpdate();
            if (r > 0) {
                b = true;
            }
            //step6: close the connection
            con.close();
        } catch (SQLException ex) {
            Logger.getLogger(StudentDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return b;
   }
   
//   public boolean deleteStudent(int id){
//       boolean b=false;
//       con=ConnectionPool.connectDB();
//       String sql="delete from studen t where sid=?";
//        try {
//            PreparedStatement pst=con.prepareStatement(sql);
//            pst.setInt(1, id);
//            int r=pst.executeUpdate();
//            if(r>0){
//                b=true;
//            }
//            con.close();
//        } catch (SQLException ex) {
//            Logger.getLogger(StudentDAO.class.getName()).log(Level.SEVERE, null, ex);
//        }
//       return b;
//   }
//   public ArrayList<StudentBean> findAll(){
//       con=ConnectionPool.connectDB();
//       ArrayList<StudentBean> list=new ArrayList<StudentBean>();
//       String sql="select * from student";
//        try {
//            PreparedStatement pst=con.prepareStatement(sql);
//            ResultSet rs=pst.executeQuery();
//            while(rs.next()){
//                StudentBean s=new StudentBean();
//                s.setSid(rs.getInt("sid"));
//                s.setName(rs.getString("name"));
//                s.setEnroll(rs.getString("enroll"));
//                s.setP(rs.getInt("p"));
//                s.setC(rs.getInt("c"));
//                s.setM(rs.getInt("m"));
//                s.setH(rs.getInt("h"));
//                s.setE(rs.getInt("e"));
//               s.setTotal(rs.getInt("total"));
//               s.setPer(rs.getFloat("per"));
//               list.add(s);
//               
//            }
//            con.close();
//        } catch (SQLException ex) {
//            Logger.getLogger(StudentDAO.class.getName()).log(Level.SEVERE, null, ex);
//        }
//       return list;
//   }
   
    public StudentBean findById(int sid){
       con=ConnectionPool.connectDB();
   StudentBean s=new StudentBean();
       String sql="select * from student where sid=?";
        try {
            PreparedStatement pst=con.prepareStatement(sql);
            pst.setInt(1, sid);
            ResultSet rs=pst.executeQuery();
            while(rs.next()){
             
                s.setSid(rs.getInt("sid"));
                s.setName(rs.getString("name"));
                s.setEnroll(rs.getString("enroll"));
                s.setP(rs.getInt("p"));
                s.setC(rs.getInt("c"));
                s.setM(rs.getInt("m"));
                s.setH(rs.getInt("h"));
                s.setE(rs.getInt("e"));
               s.setTotal(rs.getInt("total"));
               s.setPer(rs.getFloat("per"));
           
               
            }
            con.close();
        } catch (SQLException ex) {
            Logger.getLogger(StudentDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
       return s;
   }
    public static void main(String[] args) {
//       //1. addStudent()
//        String name, enroll;
//        int p, c, m, h, e;
//        Scanner sk = new Scanner(System.in);
//        System.out.println("Enter Name : ");
//        name = sk.nextLine();
//        System.out.println("Enter Enrollment No : ");
//        enroll = sk.nextLine();
//        System.out.println("Enter Sid  : ");
//        int sid = sk.nextInt();
//        System.out.println("Enter P : ");
//        p = sk.nextInt();
//        System.out.println("Enter C : ");
//        c = sk.nextInt();
//        System.out.println("Enter M : ");
//        m = sk.nextInt();
//        System.out.println("Enter H : ");
//        h = sk.nextInt();
//        System.out.println("Enter E : ");
//        e = sk.nextInt();
//        
//        StudentBean sb=new StudentBean(sid, name, enroll, p, c, m, h, e);
//        StudentDAO sd=new StudentDAO();
//        boolean b=sd.addStudent(sb);
//        if(b){
//            System.out.println("student added success");
//        }else{
//            System.out.println("Student Not Added");
//        }

//2. updateStudent

//        String name, enroll;
//        int p, c, m, h, e;
//        Scanner sk = new Scanner(System.in);
//        System.out.println("Enter Name : ");
//        name = sk.nextLine();
//        System.out.println("Enter Enrollment No : ");
//        enroll = sk.nextLine();
//        System.out.println("Enter Sid  : ");
//        int sid = sk.nextInt();
//        System.out.println("Enter P : ");
//        p = sk.nextInt();
//        System.out.println("Enter C : ");
//        c = sk.nextInt();
//        System.out.println("Enter M : ");
//        m = sk.nextInt();
//        System.out.println("Enter H : ");
//        h = sk.nextInt();
//        System.out.println("Enter E : ");
//        e = sk.nextInt();
//        
//        StudentBean sb=new StudentBean(sid, name, enroll, p, c, m, h, e);
//        StudentDAO sd=new StudentDAO();
//        boolean b=sd.updateStudent(sb);
//        if(b){
//            System.out.println("student Updated success");
//        }else{
//            System.out.println("Student Not Updated");
//        }
//3. deleteStudent
//StudentDAO sd=new StudentDAO();
//boolean b=sd.deleteStudent(111);
//if(b){
//    System.out.println("Student Deleted success");
//}else{
//    System.out.println("Student Not Deleted");
//}

////4. call findAll method


//StudentDAO sd=new StudentDAO();
//ArrayList<StudentBean> all=sd.findAll();
//for(StudentBean s:all){
//    System.out.println("SID : "+s.getSid()+"\t Name : "+s.getName()+"\t Enroll : "+s.getEnroll()+"\t  p "+s.getP()+"\t C : "+s.getC()+"\t M : "+s.getM()+"\t H : "+s.getH()+"\t E "+s.getE()+" \t total : "+s.getTotal()+"\t Percentage : "+s.getPer());
//}

//5. call findByID
StudentDAO sd=new StudentDAO();
StudentBean s=sd.findById(113);
 System.out.println("SID : "+s.getSid()+"\t Name : "+s.getName()+"\t Enroll : "+s.getEnroll()+"\t  p "+s.getP()+"\t C : "+s.getC()+"\t M : "+s.getM()+"\t H : "+s.getH()+"\t E "+s.getE()+" \t total : "+s.getTotal()+"\t Percentage : "+s.getPer());
    }
}