package in.thiru.jdbc;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Scanner;

public class MyFirstJDBCClass17 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		String URL = "jdbc:mysql://localhost:3306/myjdbcdb";
		String USER_NAME = "root";
		String PASSWORD = "123456";
		

		Connection conn = DriverManager.getConnection(URL, USER_NAME, PASSWORD);
		
		CallableStatement prepareCall = conn.prepareCall("call   GetEmployeeMinSal(?)");
		
		prepareCall.registerOutParameter(1, Types.INTEGER);
		
		prepareCall.execute();
		
		int min = prepareCall.getInt(1);
		
		System.out.println(min);
		
		

	}

}
