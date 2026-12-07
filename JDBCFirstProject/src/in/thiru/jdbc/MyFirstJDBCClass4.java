package in.thiru.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class MyFirstJDBCClass4 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		String URL = "jdbc:mysql://localhost:3306/myjdbcdb";
		String USER_NAME = "root";
		String PASSWORD = "123456";
		String DRIVER = "com.mysql.cj.jdbc.Driver";
		String QUERY="DELETE FROM BOOKS WHERE BOOK_ID IN( 21,22,23,24,25,26)";

//		1) Load the Driver class/Register the driver
		Class.forName(DRIVER);
//		2) Get Connection from Database

		Connection connection = DriverManager.getConnection(URL, USER_NAME, PASSWORD);

//
//		3) Create Statement / PreparedStatement / Callable Statement
		Statement createStatement = connection.createStatement();
//		4) Execute Query(SELECT)/ Execute Update(CREATE/UPDATE/DELETE)
		 int count = createStatement.executeUpdate(QUERY);
//		5) Process the Result

		System.out.println("no of rows effected : "+count);
//		6) Close the Connection

		connection.close();

	}

}
