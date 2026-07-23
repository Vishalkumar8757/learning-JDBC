 package com.task.dao;

import com.task.bean.UsersBean;
import com.task.utility.ConnectionPool;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Cybrom
 */
public class UsersDAO {
    Connection conn;
    public int registerUser(UsersBean ub){
        //step1
        //step2
            int r=0;
        conn=ConnectionPool.connectDB();
        //step3: write query
        String sql="insert into users values('"+ub.getUid()+"','"+ub.getName()+"','"+ub.getUserName()+"','"+ub.getPassword()+"')";
        try {
            //step4: create object of Statement
            Statement stmt=conn.createStatement();
            //step5: call executeUpdate()
            r=stmt.executeUpdate(sql);
            //step6: close the connection
            conn.close();
        } catch (SQLException ex) {
            Logger.getLogger(UsersDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return r;
    }
   
    public int loginCheck(String userName,String password){
        conn=ConnectionPool.connectDB();
        //step3: write a sql query
        String sql="select uid from users where username='"+userName+"' and password='"+password+"'";
        int r=0;
        try {
            //step4: create object of stmt
            Statement stmt=conn.createStatement();
            //step5: call executeQuery
            ResultSet rs=stmt.executeQuery(sql);
            if(rs.next()){
                r=rs.getInt("uid");
            }
            //step6: close the connection
        } catch (SQLException ex) {
            Logger.getLogger(UsersDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return r;
    }
    public static void main(String[] args) {
//        UsersBean ub=new UsersBean();
//        ub.setUid(1);
//        ub.setName("vishal");
//        ub.setUserName("Vishal@123");
//        ub.setPassword("875737");
//        
//        UsersDAO ud=new UsersDAO();
//        int x=ud.registerUser(ub);
//        if(x>0){
//            System.out.println("User Registration Success");
//        }else{
//            System.out.println("User Registration Fail");
//        }

//2. loginCheck
UsersDAO ud=new UsersDAO();
int x=ud.loginCheck("Vishal@123", "875737");
if(x>0){
    System.out.println("Login Success.........");
}else{
    System.out.println("Login Fail.....");
}
    }
}