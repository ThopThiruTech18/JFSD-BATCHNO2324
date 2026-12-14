package in.thiru.jdbc;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class ConnectionPool {

	public static Connection getConnection() throws SQLException, IOException {

		File f = new File(
				"C:\\Users\\hp\\Desktop\\JAVA_ARRAYS\\JDBCFirstProject\\src\\in\\thiru\\jdbc\\Config.properties");
		FileInputStream fis = new FileInputStream(f);

		Properties p = new Properties();
		p.load(fis);

		String URL = p.getProperty("db.url");
		String USER_NAME = p.getProperty("db.uname");
		String PASSWORD = p.getProperty("db.pwd");
		String POOL_SIZE = p.getProperty("db.poolSize");

//		db.url = jdbc:mysql://localhost:3306/myjdbcdb
//			db.uname = root
//			db.pwd = 123456
//			db.poolSize= 10

		HikariConfig config = new HikariConfig();
		config.setJdbcUrl(URL);
		config.setUsername(USER_NAME);
		config.setPassword(PASSWORD);
		config.setMaximumPoolSize(Integer.valueOf(POOL_SIZE));

		HikariDataSource dataSource = new HikariDataSource(config);
		Connection connection = dataSource.getConnection();

		return connection;
	}

	public static void main(String[] args) throws SQLException, IOException {
		Connection connection = ConnectionPool.getConnection();
	}

}
