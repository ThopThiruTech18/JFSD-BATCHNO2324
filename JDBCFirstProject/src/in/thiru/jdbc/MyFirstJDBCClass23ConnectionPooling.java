package in.thiru.jdbc;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class MyFirstJDBCClass23ConnectionPooling {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		String URL = "jdbc:mysql://localhost:3306/myjdbcdb";
		String USER_NAME = "root";
		String PASSWORD = "123456";

		HikariConfig config = new HikariConfig();
		config.setJdbcUrl(URL);
		config.setUsername(USER_NAME);
		config.setPassword(PASSWORD);

		config.setMaximumPoolSize(10);
		config.setMinimumIdle(5);

		HikariDataSource dataSource = new HikariDataSource(config);
		Connection connection = dataSource.getConnection();

		String QUARY = "INSERT INTO BOOKS VALUES(32,'ADV JAVA','KIRAN',500)";

		Statement createStatement = connection.createStatement();

		int count = createStatement.executeUpdate(QUARY);
		System.out.println("No of rows are effected " + count);

		createStatement.close();

	}

}
