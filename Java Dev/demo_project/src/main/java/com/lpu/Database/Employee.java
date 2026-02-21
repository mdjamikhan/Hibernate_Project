package com.lpu.Database;

 import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Employee {
	private static String url = "jdbc:mysql://localhost:3306/EMPLOYEE";
	private static String user = "root";
	private static String password = "Jamikhan@09";
	private static Connection con;
 
	static {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			con = DriverManager.getConnection(url, user, password);

		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}

	public static void saveEmployee() throws SQLException {
		  Statement stm = con.createStatement();
        String query = "CREATE TABLE IF NOT EXISTS EMPLOYEE2 ("
                + "EMPLOYEE_ID INT PRIMARY KEY, "
                + "NAME VARCHAR(50), "
                + "SAL DECIMAL(10,2), "
                + "EMAIL VARCHAR(100), "
                + "PHONE VARCHAR(15)"
                + ")";
        stm.executeUpdate(query);

	}
	public static void insertEmployee() throws SQLException {
		Statement stm=con.createStatement();
 	 String sql = "INSERT INTO EMPLOYEE2 VALUES (1,'khan',10000, 'kjami2911@gmail', '75443')";
 
	 stm.executeUpdate(sql);
		 
	}
	public static void UpdateEmployee() throws SQLException {
		Statement stm=con.createStatement();
		String sql = "UPDATE   EMPLOYEE2 SET NAME='MD JAMI KHAN' WHERE EMPLOYEE_ID=1";
		stm.executeUpdate(sql);
		System.out.println("Update Successfully");
		
	}
	public static void preparedStatementEmployee() throws SQLException {
		Statement stm=con.createStatement();
		PreparedStatement ps=con.prepareStatement("insert into employee2 values(?,?,?,?,?)");
		 ps.setInt(1, 3);
		 ps.setString(2, "MD Adil Khan");
		 ps.setDouble(3, 1200000);
		 ps.setString(4, "adil@gmail.com");
		 ps.setString(5, "997865");
		 ps.execute();
	}
	public static void deleteEmployee() throws SQLException {
		Statement stm=con.createStatement();
		String sql = "DELETE FROM EMPLOYEE2 WHERE EMPLOYEE_ID = 1;";
		stm.executeUpdate(sql);
		System.out.println("Update Successfully");
		
	}
	public static void fetchData() throws SQLException {
		Statement stm=con.createStatement();
		String sql="SELECT * FROM EMPLOYEE2";
		stm.executeQuery(sql);
		ResultSet rs=stm.getResultSet();
		System.out.println("Data is Printing");
		while(rs.next()) {
			int id=rs.getInt("EMPLOYEE_ID");
			String name=rs.getString("Name");
	        double sal = rs.getDouble("SAL");
	        String email = rs.getString("EMAIL");
	        String phone = rs.getString("PHONE");
	        System.out.println("ID: "+id+" Name: "+name+" salary: "+sal+" email: "+email+" phone: "+phone);
		}
	}
	public static void findById() throws SQLException {
		Statement stm=con.createStatement();
		String sql="SELECT NAME FROM EMPLOYEE2 WHERE EMPLOYEE_ID=2";
		stm.executeQuery(sql);
		ResultSet rs=stm.getResultSet();
		if(rs.next()) {
		String name=rs.getString("Name");
		System.out.println(name);
		}
		else {
			System.out.println("No data is available");
		}
		
	}
	public static void main(String [] args) throws SQLException {
		//Employee.saveEmployee();
		//Employee.insertEmployee();
		//Employee.UpdateEmployee();
		Scanner sc=new Scanner(System.in);
		int id=sc.nextInt();
		String name=sc.nextLine();
		double sal=sc.nextDouble();
		String email=sc.nextLine();
		String phone=sc.nextLine();
		
		Employee.preparedStatementEmployee();
		Employee.fetchData();
		Employee.findById();
	}
}
