package in.thiru.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class MyFirstJDBCClass13 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		String URL = "jdbc:mysql://localhost:3306/myjdbcdb";
		String USER_NAME = "root";
		String PASSWORD = "123456";

//		SALES  -> 10
//		IT     -> 20
//		FINANCE -> 15
//		HR -> 12
//

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Sales Dept Hike : ");
		int salesHike = sc.nextInt();
		System.out.println("Enter the IT Dept Hike : ");
		int itHike = sc.nextInt();
		System.out.println("Enter the Finance Dept Hike : ");
		int financeHike = sc.nextInt();
		System.out.println("Enter the HR Dept Hike : ");
		int hrHike = sc.nextInt();

		String SQL_QUERY = "UPDATE EMPLOYEE SET EMP_SALARY = ? WHERE EMP_ID = ? ";

		Connection conn = DriverManager.getConnection(URL, USER_NAME, PASSWORD);

		PreparedStatement prepareStatement2 = conn.prepareStatement("select * from employee");
		ResultSet totalResult = prepareStatement2.executeQuery(); // 100 records

		PreparedStatement prepareStatement = conn.prepareStatement(SQL_QUERY);

		while (totalResult.next()) {
			int id = totalResult.getInt("EMP_ID");
			String DEPT = totalResult.getString("EMP_DEPT");
			int existing = totalResult.getInt("EMP_SALARY");

//			HR
//			IT
//			Finance
//			Sales

			if (DEPT.equalsIgnoreCase("Sales")) {
				int newSal = existing + ((existing * salesHike) / 100);
				setValues(prepareStatement, id, newSal);
			}

			if (DEPT.equalsIgnoreCase("IT")) {
				int newSal = existing + ((existing * itHike) / 100);
				setValues(prepareStatement, id, newSal);
			}
			if (DEPT.equalsIgnoreCase("Finance")) {
				int newSal = existing + ((existing * financeHike) / 100);
				setValues(prepareStatement, id, newSal);
			}

			if (DEPT.equalsIgnoreCase("HR")) {
				int newSal = existing + ((existing * hrHike) / 100);
				setValues(prepareStatement, id, newSal);
			}

		}

		conn.close();

	}

	private static void setValues(PreparedStatement prepareStatement, int id, int newSal) throws SQLException {
		prepareStatement.setInt(1, newSal);
		prepareStatement.setInt(2, id);

		int executeUpdate = prepareStatement.executeUpdate();
	}

}
