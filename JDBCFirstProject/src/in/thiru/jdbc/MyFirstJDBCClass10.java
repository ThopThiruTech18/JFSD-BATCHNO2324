package in.thiru.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class MyFirstJDBCClass10 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		String URL = "jdbc:mysql://localhost:3306/myjdbcdb";
		String USER_NAME = "root";
		String PASSWORD = "123456";
		String DRIVER = "com.mysql.cj.jdbc.Driver";

		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the book price");
		double price = sc.nextDouble();

        StringBuilder query=new StringBuilder("Select * from books");
        
        
        if(price > 0)
        {
        	query.append(" Where price < ? ");   //Select * from books  Where price < ?
        }
        
        
        

//		1) Load the Driver class/Register the driver
		Class.forName(DRIVER);
//		2) Get Connection from Database

		Connection connection = DriverManager.getConnection(URL, USER_NAME, PASSWORD);

//
		
		
//		3) Create Statement / PreparedStatement / Callable Statement
		PreparedStatement prepareStatement = connection.prepareStatement(query.toString());
//		4) Execute Query(SELECT)/ Execute Update(CREATE/UPDATE/DELETE)
		
	
		if(price > 0)
		{
			prepareStatement.setDouble(1, price);
		}
		
		
		ResultSet result = prepareStatement.executeQuery();
		

		
		while(result.next())
		{
			int id = result.getInt(1);
			String name = result.getString(2);
			String author = result.getString(3);
			double price1 = result.getDouble(4);
			System.out.println(id + " : " + name + " : " + author+" : "+price1);
		}

		connection.close();

	}

}
