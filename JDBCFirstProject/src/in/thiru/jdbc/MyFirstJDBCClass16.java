package in.thiru.jdbc;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class MyFirstJDBCClass16 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		String URL = "jdbc:mysql://localhost:3306/myjdbcdb";
		String USER_NAME = "root";
		String PASSWORD = "123456";
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the employee id");
		int id = sc.nextInt();

		Connection conn = DriverManager.getConnection(URL, USER_NAME, PASSWORD);
		
		CallableStatement prepareCall = conn.prepareCall("call  getEmployeeById(?)");
		
		prepareCall.setInt(1, id);
		
		boolean isProcedureAvailable = prepareCall.execute();
		
		if(isProcedureAvailable)
		{
			ResultSet resultSet = prepareCall.getResultSet();
			while(resultSet.next())
			{
				int empId = resultSet.getInt(1);
				String empName = resultSet.getString(2);
				int empSal = resultSet.getInt(3);
				String empDept = resultSet.getString(4);
				String empGender = resultSet.getString(5);
				String location = resultSet.getString(6);
				
				
				System.out.println("empId : "+empId+"  empName : "+empName+"  empSal : "+empSal+"  empDept : "+empDept+"  empGender : "+empGender+"  location : "+location);
				
			}
		}
		
		

	}

}
