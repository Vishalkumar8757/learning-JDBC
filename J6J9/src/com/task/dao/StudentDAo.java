 
package com.task.dao;

import com.task.bean.StudentBean;
import com.task.utility.ConnectionPool;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

 
public class StudentDAo {

    private static StudentBean s;
    Connection conn;
    public int addStudent(StudentBean sb){
        //step1 and step2
        int r=0;
      conn=ConnectionPool.connectDB();
      //Step3: Write SQL Query
      int t=sb.getP()+sb.getC()+sb.getM()+sb.getH()+sb.getE();
      float pr=t/5.0f;
              String sql="insert into Student values('"+sb.getSid()+"','"+sb.getName()+"','"+sb.getEnroll()+"','"+sb.getP()+"','"+sb.getC()+"','"+sb.getM()+"','"+sb.getH()+"','"+sb.getE()+"','"+t+"','"+pr+"')";
        try {
            //step4: Create Object of Statement
            Statement stmt=conn.createStatement();
            //step5: call executeUpdate
           r=stmt.executeUpdate(sql);
           conn.close();
        } catch (SQLException ex) {
            Logger.getLogger(StudentDAo.class.getName()).log(Level.SEVERE, null, ex);
        }
        //step6: close the connection
       
        return r;
    }
//    ===========================Update================================
    
       public int updateStudent(StudentBean sb){
        //step1 and step2
        int r=0;
      conn=ConnectionPool.connectDB();
      //Step3: Write SQL Query
      int t=sb.getP()+sb.getC()+sb.getM()+sb.getH()+sb.getE();
      float pr=t/5.0f;
              String sql="update student set name='"+sb.getName()+"',enroll='"+sb.getEnroll()+"',p='"+sb.getP()+"',c='"+sb.getC()+"',m='"+sb.getM()+"',h='"+sb.getH()+"',e='"+sb.getE()+"',total='"+t+"', per='"+pr+"'";
        try {
            //step4: Create Object of Statement
            Statement stmt=conn.createStatement();
            //step5: call executeUpdate
           r=stmt.executeUpdate(sql);
           conn.close();
        } catch (SQLException ex) {
            Logger.getLogger(StudentDAo.class.getName()).log(Level.SEVERE, null, ex);
        }
        //step6: close the connection
       
        return r;
    }
//=================Delete===========================================

     public int deleteStudent(int sid){
        //step1 and step2
        int r=0;
      conn=ConnectionPool.connectDB();
      //Step3: Write SQL Query
     
              String sql="delete from student where sid='"+sid+"'";
        try {
            //step4: Create Object of Statement
            Statement stmt=conn.createStatement();
            //step5: call executeUpdate
           r=stmt.executeUpdate(sql);
           conn.close();
        } catch (SQLException ex) {
            Logger.getLogger(StudentDAo.class.getName()).log(Level.SEVERE, null, ex);
        }
        //step6: close the connection
       
        return r;
    } 
//===========================FindbyAll========================================

     public ArrayList<StudentBean> findAll(){
         conn=ConnectionPool.connectDB();
         String sql="select * from student";
         ArrayList<StudentBean> all=new ArrayList<StudentBean>();
        try {
            Statement stmt=conn.createStatement();
            ResultSet rs=stmt.executeQuery(sql);
            while(rs.next()){
                StudentBean sb=new StudentBean();
                sb.setSid(rs.getInt("sid"));
                sb.setName(rs.getString("name"));
                sb.setEnroll(rs.getString("enroll"));
                sb.setP(rs.getInt("p"));
                sb.setC(rs.getInt("c"));
                sb.setM(rs.getInt("m"));
                sb.setH(rs.getInt("h"));
                sb.setE(rs.getInt("e"));
                sb.setTotal(rs.getInt("total"));
                sb.setPer(rs.getFloat("per"));
                all.add(sb);  
            }
            conn.close();
        } catch (SQLException ex) {
            Logger.getLogger(StudentDAo.class.getName()).log(Level.SEVERE, null, ex);
        }
        return all;
     }
//=========================FindbID=======================
     public StudentBean findById(int sid){
         conn=ConnectionPool.connectDB();
         String sql="select * from student where sid='"+sid+"'";
            StudentBean sb=new StudentBean();
        try {
            Statement stmt=conn.createStatement();
            ResultSet rs=stmt.executeQuery(sql);
           if(rs.next()){
           
                sb.setSid(rs.getInt("sid"));
                sb.setName(rs.getString("name"));
                sb.setEnroll(rs.getString("enroll"));
                sb.setP(rs.getInt("p"));
                sb.setC(rs.getInt("c"));
                sb.setM(rs.getInt("m"));
                sb.setH(rs.getInt("h"));
                sb.setE(rs.getInt("e"));
                sb.setTotal(rs.getInt("total"));
                sb.setPer(rs.getFloat("per"));
         
            }
            conn.close();
        } catch (SQLException ex) {
            Logger.getLogger(StudentDAo.class.getName()).log(Level.SEVERE, null, ex);
        }
        return sb;
     }
    public static void main(String[] args) {
//        StudentBean s=new StudentBean();
//        s.setSid(106);
//        s.setName("lavkush kumar");
//        s.setEnroll("0123CS1566");
//        s.setP(69);
//        s.setC(78);
//        s.setM(85);
//        s.setH(82);
//        s.setE(77);
//       
//       //create Object of StudentDAO class
//       StudentDAo sd=new StudentDAo();
//       int r=sd.addStudent(s);
//        if(r>0){
//            System.out.println("Student Added Success into database");
//        }
//        else{
//            System.out.println("Student Not Added into database");
//        }
//=======================================

//2. update
 StudentDAo sd=new StudentDAo();
       int r=sd.updateStudent(s);
        if(r>0){
            System.out.println("Student update Success into database");
        }
        else{
            System.out.println("Student Not update into database");
        }
//3. call deleteStudent()
//StudentDAo sd=new StudentDAo();
//int r=sd.deleteStudent(106);
//if(r>0){
//    System.out.println("Student Deleted Success");
//}else{
//    System.out.println("Student Not Deleted");
//}
//4. call findAll method
//StudentDAo sd=new StudentDAo();
//ArrayList<StudentBean> list=sd.findAll();
//for(StudentBean x:list){
//    System.out.println("  "+x.getSid()+"    "+x.getName()+"   "+x.getEnroll()+"   "+x.getP()+"   "+x.getC()+"   "+x.getM()+"   "+x.getH()+"   "+x.getE()+"   "+x.getTotal()+"   "+x.getPer());
//}
//5. call findById()
//StudentDAo sd=new StudentDAo();
//StudentBean x=sd.findById(102);
//System.out.println("  "+x.getSid()+"    "+x.getName()+"   "+x.getEnroll()+"   "+x.getP()+"   "+x.getC()+"   "+x.getM()+"   "+x.getH()+"   "+x.getE()+"   "+x.getTotal()+"   "+x.getPer());
    }
}
