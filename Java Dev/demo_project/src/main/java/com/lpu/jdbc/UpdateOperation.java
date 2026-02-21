package com.lpu.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateOperation {
	public static void main(String[] args) throws SQLException {
		String url="jdbc:mysql://localhost:3306/testdb";
		
		String user="root";
		String password="Jamikhan@09";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con=DriverManager.getConnection(url,user,password);
			
			String updateData= "update student set name='md jami khan' where id=1";
			Statement stm=con.createStatement( );
			stm.executeUpdate(updateData);
			System.out.println("updated successfully");
		} catch (ClassNotFoundException e) {
		 
			e.printStackTrace();
		}
	}

}
