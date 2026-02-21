package com.lpu.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class saveOperation {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/EMPLOYEE";
        String user = "root";
        String password = "Jamikhan@09";

        try {
            // Load driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create connection
            Connection con = DriverManager.getConnection(url, user, password);

            // Create statement
            Statement stmt = con.createStatement();

             String sql = "INSERT INTO student VALUES (NULL,'khan', '9998887776', 75)";
 
            int rows = stmt.executeUpdate(sql);
 
            if (rows > 0) {
                System.out.println("✅ Data inserted successfully!");
            }
 
 
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
