package com.jsp.employeemanagementsystem;
import java.sql.*;
import java.util.Scanner;

public class Delete {

	public static void main(String[] args){
		// TODO Auto-generated method stub
		try {
			Class.forName("org.postgresql.Driver");
			String url="jdbc:postgresql://localhost:5432/EmployeeManagement";
			String user="postgres";
			String pass="root";
			Connection con=DriverManager.getConnection(url,user,pass);
			System.out.println(con);
			String sql="Delete From emp Where id=?";
			PreparedStatement pt = con.prepareStatement(sql);
			Scanner obj=new Scanner(System.in);
			System.out.println("Enter How Many Employees You Want To delete");
			int count=obj.nextInt();
			obj.nextLine();
			for(int i=1;i<=count;i++)
			{
			System.out.println("Enter employee id");
			int id=obj.nextInt();
			
			pt.setInt(1, id);
			
			System.out.println(" deleted successfully");
			pt.execute();
			
			}
			
			con.close();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}



