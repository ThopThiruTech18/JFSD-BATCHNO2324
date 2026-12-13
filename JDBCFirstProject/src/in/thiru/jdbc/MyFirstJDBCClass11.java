package in.thiru.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class MyFirstJDBCClass11 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		String URL = "jdbc:mysql://localhost:3306/myjdbcdb";
		String USER_NAME = "root";
		String PASSWORD = "123456";
		String DRIVER = "com.mysql.cj.jdbc.Driver";

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the department name :");
		String DEPARTMENT_NAME = sc.nextLine();

		System.out.println("Enter the location : ");
		String LOCATION = sc.nextLine();

		System.out.println("Enter the Gender : ");
		String GENDER = sc.nextLine();

		StringBuilder sb = new StringBuilder("Select * from EMPLOYEE where 1=1");

		if (DEPARTMENT_NAME != null && !DEPARTMENT_NAME.equals("null")) {
			sb.append(" AND  EMP_DEPT = ?");
		}
		if (LOCATION != null && !LOCATION.equals("null")) {
			sb.append(" AND  WORK_LOCATION = ?");
		}

		if (GENDER != null && !GENDER.equals("null")) {
			sb.append(" AND  EMP_GENDER = ?");
		}

		Connection connection = DriverManager.getConnection(URL, USER_NAME, PASSWORD);

		PreparedStatement prepareStatement = connection.prepareStatement(sb.toString());
		
		int index=1;

		if (DEPARTMENT_NAME != null && !DEPARTMENT_NAME.equals("null")) {
			prepareStatement.setString(index++, DEPARTMENT_NAME);
		}
		if (LOCATION != null && !LOCATION.equals("null")) {
			prepareStatement.setString(index++, LOCATION);
		}

		if (GENDER != null && !GENDER.equals("null")) {
			prepareStatement.setString(index++, GENDER);
		}

		ResultSet result = prepareStatement.executeQuery();

		while (result.next()) {
			int EMP_ID = result.getInt("EMP_ID");
			String EMP_NAME = result.getString("EMP_NAME");
			int EMP_SALARY = result.getInt("EMP_SALARY");
			String EMP_DEPT = result.getString("EMP_DEPT");
			String EMP_GENDER = result.getString("EMP_GENDER");
			String WORK_LOCATION = result.getString("WORK_LOCATION");

			System.out.println(EMP_ID + " : " + EMP_NAME + " : " + EMP_SALARY + " : " + EMP_DEPT + " : " + EMP_GENDER
					+ " : " + WORK_LOCATION);
		}

	}

}
