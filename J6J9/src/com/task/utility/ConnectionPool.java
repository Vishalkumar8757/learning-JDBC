 
package com.task.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
 
public class ConnectionPool {
    static Connection conn;
    public static Connection connectDB(){
        try {
            //step1: Register  the driver
            Class.forName("com.mysql.jdbc.Driver");
            //step2: Create the Connection
            conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/june9", "root", "Vishalkumar@8757");
            System.out.println("Database connectivity success");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(ConnectionPool.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(ConnectionPool.class.getName()).log(Level.SEVERE, null, ex);
        }
        return conn;
    }
    public static void main(String[] args) {
        connectDB();
    }
}
