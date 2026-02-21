package com.lpu.Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class InsetrOperation {
	public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/EMPLOYEE";
        String user = "root";
        String password = "Jamikhan@09";

        try {
            // Load driver
            Class.forName("com.mysql.cj.jdbc.Driver");

             Connection con = DriverManager.getConnection(url, user, password);

             Statement stmt = con.createStatement();

             String sql = "INSERT INTO EMPLOYEE VALUES (1,'khan',10000, 'kjami2911@gmail', '75443')";
 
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
