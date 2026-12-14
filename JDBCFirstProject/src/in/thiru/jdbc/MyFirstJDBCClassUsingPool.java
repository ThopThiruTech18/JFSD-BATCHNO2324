//package in.thiru.jdbc;
//
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.sql.Statement;
//
//public class MyFirstJDBCClassUsingPool {
//
//	public static void main(String[] args) throws ClassNotFoundException, SQLException {
//
//
//			String QUERY="select * from books";
//
////		2) Get Connection from Database
//
//	       Connection connection = ConnectionPool.getConnection();
//	//
////			3) Create Statement / PreparedStatement / Callable Statement
//			Statement createStatement = connection.createStatement();
////			4) Execute Query(SELECT)/ Execute Update(CREATE/UPDATE/DELETE)
//			ResultSet result = createStatement.executeQuery(QUERY);
////			5) Process the Result
//
//			while (result.next()) {
//				int id = result.getInt(1);
//				String name = result.getString(2);
//				String author = result.getString(3);
//				int price = result.getInt(4);
//				System.out.println(id + " : " + name + " : "+author+" : " + price);
//
//			}
////			6) Close the Connection
//
//			connection.close();
//
//
//	}
//
//}
