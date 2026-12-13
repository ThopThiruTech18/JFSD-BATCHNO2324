package in.thiru.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class MyFirstJDBCClass12 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		String URL = "jdbc:mysql://localhost:3306/myjdbcdb";
		String USER_NAME = "root";
		String PASSWORD = "123456";

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the hike percentage");
		int HIKE = sc.nextInt();

		String SQL_QUERY = "UPDATE EMPLOYEE SET EMP_SALARY = ? WHERE EMP_ID = ? ";

		Connection conn = DriverManager.getConnection(URL, USER_NAME, PASSWORD);

		PreparedStatement prepareStatement2 = conn.prepareStatement("select * from employee");
		ResultSet totalResult = prepareStatement2.executeQuery(); //100 records

		PreparedStatement prepareStatement = conn.prepareStatement(SQL_QUERY);

		while (totalResult.next()) {
			int id = totalResult.getInt("EMP_ID");
			int existing = totalResult.getInt("EMP_SALARY");
			int newSal = existing + ((existing * HIKE) / 100);

			prepareStatement.setInt(1, newSal);
			prepareStatement.setInt(2, id);

			int executeUpdate = prepareStatement.executeUpdate();

		}
		
		conn.close();

	}

}
