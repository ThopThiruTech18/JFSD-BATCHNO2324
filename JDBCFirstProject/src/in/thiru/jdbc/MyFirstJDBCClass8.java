package in.thiru.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class MyFirstJDBCClass8 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		String URL = "jdbc:mysql://localhost:3306/myjdbcdb";
		String USER_NAME = "root";
		String PASSWORD = "123456";
		String DRIVER = "com.mysql.cj.jdbc.Driver";

		String username = "admin";
		String password =  "' OR '1'='1";

//		String QUERY="DELETE FROM BOOKS WHERE BOOK_ID IN( 21,22,23,24,25,26)";

		String QUERY = "SELECT * FROM USERS WHERE USERNAME = ? AND PASSWORD = ? ";

//		1) Load the Driver class/Register the driver
		Class.forName(DRIVER);
//		2) Get Connection from Database

		Connection connection = DriverManager.getConnection(URL, USER_NAME, PASSWORD);

//
//		3) Create Statement / PreparedStatement / Callable Statement
		PreparedStatement prepareStatement = connection.prepareStatement(QUERY);
//		4) Execute Query(SELECT)/ Execute Update(CREATE/UPDATE/DELETE)
		
		prepareStatement.setString(1, username);
		prepareStatement.setString(2, password);
		
		ResultSet executeQuery = prepareStatement.executeQuery();
		

//		5) Process the Result
		if (executeQuery.next()) {
			System.out.println("Login is successfull");
		} else {
			System.out.println("Login is Failed");
		}
//		6) Close the Connection

		connection.close();

	}

}
