package com.jsp.employeemanagementsystem;
import java.sql.*;
import java.util.Scanner;

public class AddEmployee {

	public static void main(String[] args){
		// TODO Auto-generated method stub
		try {
			Class.forName("org.postgresql.Driver");
			String url="jdbc:postgresql://localhost:5432/EmployeeManagement";
			String user="postgres";
			String pass="root";
			Connection con=DriverManager.getConnection(url,user,pass);
			System.out.println(con);
			String sql="INSERT INTO emp VALUES(?,?,?,?)";
			PreparedStatement pt = con.prepareStatement(sql);
			Scanner obj=new Scanner(System.in);
			System.out.println("Enter How Many Employees You Want To add");
			int count=obj.nextInt();
			obj.nextLine();
			for(int i=1;i<=count;i++)
			{
			System.out.println("Enter employee id");
			int id=obj.nextInt();
			obj.nextLine();
			System.out.println("Enter employee name");
			String e_name=obj.nextLine();
			
			
			System.out.println("Enter employee salary");
			double salary=obj.nextDouble();
			obj.nextLine();
			System.out.println("Enter employee department");
			String d_name=obj.nextLine();
			
			
			
			
			pt.setInt(1, id);
			pt.setString(2,e_name );
			pt.setDouble(3, salary);
			pt.setString(4, d_name);
			System.out.println(e_name+" added successfully");
			pt.execute();
			
			}
			
			con.close();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}



