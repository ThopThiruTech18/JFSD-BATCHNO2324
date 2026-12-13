package in.thiru.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class MyFirstJDBCClass22Tx {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		String URL = "jdbc:mysql://localhost:3306/myjdbcdb";
		String USER_NAME = "root";
		String PASSWORD = "123456";

		Connection connection = DriverManager.getConnection(URL, USER_NAME, PASSWORD);

		String EMP_QUERY = "INSERT INTO EMP VALUES(?,?,?)";
		String ADD_QUERY = "INSERT INTO ADDRESS VALUES(?,?,?,?)";

		PreparedStatement pstmt1 = connection.prepareStatement(EMP_QUERY);

		connection.setAutoCommit(false);
		
		// Setting the data for the Employee
		pstmt1.setInt(1, 101);
		pstmt1.setString(2, "John");
		pstmt1.setDouble(3, 1000.00);

		pstmt1.executeUpdate();
		
		System.out.println("Record inserted into the employee table");
		
		
		String name=null;
		name.toLowerCase();

		// Setting the data for the Dept table
		pstmt1 = connection.prepareStatement(ADD_QUERY);
		pstmt1.setString(1, "Hyd");
		pstmt1.setString(2, "TG");
		pstmt1.setString(3, "India");
		pstmt1.setInt(4, 101);
		
		pstmt1.executeUpdate();
		System.out.println("Record inserted into the ADDRESS table");
		
		connection.commit();

		connection.close();
		pstmt1.close();

	}

}
