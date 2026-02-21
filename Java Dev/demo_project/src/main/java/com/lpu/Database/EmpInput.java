package com.lpu.Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class EmpInput {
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
		//Statement stm = con.createStatement();
 		String query = "CREATE TABLE IF NOT EXISTS EMPLOYEE2 (" + "EMPLOYEE_ID INT PRIMARY KEY, " + "NAME VARCHAR(50), "
				+ "SAL DECIMAL(10,2), " + "EMAIL VARCHAR(100), " + "PHONE VARCHAR(15)" + ")";
 		
 		PreparedStatement ps=con.prepareStatement( query);
		ps.executeUpdate(query);

	}

	public static void preparedStatementEmployee(int id, String name, double sal, String email, String phone)
			throws SQLException {
		Statement stm = con.createStatement();
		PreparedStatement ps = con.prepareStatement("insert into employee2 values(?,?,?,?,?)");
		ps.setInt(1, id);
		ps.setString(2, name);
		ps.setDouble(3, sal);
		ps.setString(4, email);
		ps.setString(5, phone);
		ps.execute();
	}

	public static void update() throws SQLException {
		Scanner sc = new Scanner(System.in);
		int id = sc.nextInt();
		sc.nextLine();
		String name = sc.nextLine();

		Statement stm = con.createStatement();
		PreparedStatement ps = con.prepareStatement("update employee2 set NAME=? where  EMPLOYEE_ID=?");
		ps.setString(1, name);
		ps.setInt(2, id);
		ps.execute();

	}

	public static void deleteDetails() throws SQLException {
		Scanner sc = new Scanner(System.in);
		int id = sc.nextInt();
		Statement stm = con.createStatement();
		PreparedStatement ps = con.prepareStatement("delete from employee2  where  EMPLOYEE_ID=?");

		ps.setInt(1, id);
		ps.execute();

	}

	public static void findDetails() throws SQLException {
		Scanner sc = new Scanner(System.in);
		int id = sc.nextInt();
		Statement stm = con.createStatement();
		PreparedStatement ps = con.prepareStatement("select * from employee2 where id=?");

		ps.setInt(1, id);
		ps.execute();
		ResultSet rs = ps.getResultSet();
		String name = rs.getString("NAME");
		if (rs.next()) {
			System.out.println(name);

		} else {
			System.out.println("No data is availavle");
		}

	}

	public static void fetchData() throws SQLException {
		Statement stm = con.createStatement();
		String sql = "SELECT * FROM EMPLOYEE2";
		stm.executeQuery(sql);
		ResultSet rs = stm.getResultSet();
		System.out.println("Data is Printing");
		while (rs.next()) {
			int id = rs.getInt("EMPLOYEE_ID");
			String name = rs.getString("Name");
			double sal = rs.getDouble("SAL");
			String email = rs.getString("EMAIL");
			String phone = rs.getString("PHONE");
			System.out.println(
					"ID: " + id + " Name: " + name + " salary: " + sal + " email: " + email + " phone: " + phone);
		}
	}

	public static void main(String[] args) throws SQLException {
		EmpInput.saveEmployee();

		Scanner sc = new Scanner(System.in);

		while (true) {
			int n = sc.nextInt();
			switch (n) {
			case 1:
				 saveEmployee();
				break;
			case 2:
				System.out.print("Enter ID: ");
				int id = sc.nextInt();
				sc.nextLine();

				System.out.print("Enter Name: ");
				String name = sc.nextLine();

				System.out.print("Enter Salary: ");
				double sal = sc.nextDouble();
				sc.nextLine();

				System.out.print("Enter Email: ");
				String email = sc.nextLine();

				System.out.print("Enter Phone: ");
				String phone = sc.nextLine();

				EmpInput.preparedStatementEmployee(id, name, sal, email, phone);

				break;

			case 3:
				 update();
				break;

			case 4:
				 fetchData();
				break;
				
			case 5	:
				 deleteDetails();
				 break;
				
			case 6:
				System.out.println("Thank u");
				return;
				

			}
		
		}

	}

}
