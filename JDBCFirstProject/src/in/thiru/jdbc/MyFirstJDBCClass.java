package in.thiru.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class MyFirstJDBCClass {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		String URL = "jdbc:mysql://localhost:3306/myjdbcdb";
		String USER_NAME = "root";
		String PASSWORD = "123456";
		String DRIVER = "com.mysql.cj.jdbc.Driver";
		String QUERY="select * from books";

//		1) Load the Driver class/Register the driver
		Class.forName(DRIVER);
//		2) Get Connection from Database

		Connection connection = DriverManager.getConnection(URL, USER_NAME, PASSWORD);

//
//		3) Create Statement / PreparedStatement / Callable Statement
		Statement createStatement = connection.createStatement();
//		4) Execute Query(SELECT)/ Execute Update(CREATE/UPDATE/DELETE)
		ResultSet result = createStatement.executeQuery(QUERY);
//		5) Process the Result

		while (result.next()) {
			int id = result.getInt(1);
			String name = result.getString(2);
			int price = result.getInt(3);
			System.out.println(id + " : " + name + " : " + price);

		}
//		6) Close the Connection

		connection.close();

	}

}
