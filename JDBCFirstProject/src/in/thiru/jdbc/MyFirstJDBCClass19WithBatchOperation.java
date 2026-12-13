package in.thiru.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class MyFirstJDBCClass19WithBatchOperation {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		String URL = "jdbc:mysql://localhost:3306/myjdbcdb";
		String USER_NAME = "root";
		String PASSWORD = "123456";

		Connection connection = DriverManager.getConnection(URL, USER_NAME, PASSWORD);

		Statement stmt = connection.createStatement();

		long startTime = System.currentTimeMillis();
		
		
		   // BATCH OPERATION - 100 RECORDS

        stmt.addBatch("INSERT INTO books_thiru VALUES(101, 'Java', 1500)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(102, 'Python', 2000)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(103, 'SQL', 1200)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(104, 'Spring Boot', 2500)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(105, 'Hibernate', 1800)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(106, 'AI', 2800)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(107, 'ML', 3800)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(108, 'Data Science', 4800)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(109, 'AWS', 3000)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(110, 'Docker', 2200)");

        stmt.addBatch("INSERT INTO books_thiru VALUES(111, 'JavaScript', 1600)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(112, 'React', 2200)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(113, 'Angular', 2400)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(114, 'Vue JS', 2100)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(115, 'Node JS', 2300)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(116, 'Express JS', 1900)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(117, 'HTML', 800)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(118, 'CSS', 900)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(119, 'Bootstrap', 1100)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(120, 'TypeScript', 1800)");

        stmt.addBatch("INSERT INTO books_thiru VALUES(121, 'C Programming', 1000)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(122, 'C++', 1300)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(123, 'C Sharp', 1500)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(124, 'PHP', 1400)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(125, 'Ruby', 1700)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(126, 'Go Language', 2000)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(127, 'Kotlin', 1900)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(128, 'Swift', 2100)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(129, 'Rust', 2500)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(130, 'Scala', 2300)");

        stmt.addBatch("INSERT INTO books_thiru VALUES(131, 'Spring Framework', 2600)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(132, 'Spring MVC', 2400)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(133, 'Spring Security', 2700)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(134, 'Spring Data JPA', 2800)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(135, 'Microservices', 3200)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(136, 'Hibernate ORM', 2200)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(137, 'JDBC', 1200)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(138, 'Servlets', 1300)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(139, 'JSP', 1400)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(140, 'Java EE', 2000)");

        stmt.addBatch("INSERT INTO books_thiru VALUES(141, 'MySQL', 1800)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(142, 'Oracle DB', 2400)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(143, 'PostgreSQL', 2200)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(144, 'MongoDB', 2100)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(145, 'Redis', 1700)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(146, 'Cassandra', 2500)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(147, 'DynamoDB', 2600)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(148, 'SQLite', 1000)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(149, 'SQL Server', 2300)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(150, 'MariaDB', 1900)");

        stmt.addBatch("INSERT INTO books_thiru VALUES(151, 'Data Structures', 1800)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(152, 'Algorithms', 2000)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(153, 'Design Patterns', 2400)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(154, 'System Design', 3000)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(155, 'Operating Systems', 1700)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(156, 'Computer Networks', 1600)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(157, 'DBMS', 1500)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(158, 'Computer Architecture', 1800)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(159, 'Software Engineering', 1900)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(160, 'Cloud Computing', 2800)");

        stmt.addBatch("INSERT INTO books_thiru VALUES(161, 'AWS Cloud', 3000)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(162, 'Microsoft Azure', 2900)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(163, 'Google Cloud', 2800)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(164, 'Docker Advanced', 2200)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(165, 'Kubernetes', 3200)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(166, 'Jenkins', 1800)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(167, 'Git', 900)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(168, 'GitHub', 1100)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(169, 'Maven', 1300)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(170, 'Gradle', 1400)");

        stmt.addBatch("INSERT INTO books_thiru VALUES(171, 'Artificial Intelligence', 3500)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(172, 'Machine Learning', 3200)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(173, 'Deep Learning', 3800)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(174, 'Generative AI', 4200)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(175, 'Agentic AI', 4500)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(176, 'NLP', 3400)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(177, 'Computer Vision', 3600)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(178, 'Neural Networks', 3100)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(179, 'TensorFlow', 2900)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(180, 'PyTorch', 3000)");

        stmt.addBatch("INSERT INTO books_thiru VALUES(181, 'LangChain', 2800)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(182, 'LangGraph', 3200)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(183, 'RAG', 3000)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(184, 'Vector Databases', 3100)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(185, 'ChromaDB', 2400)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(186, 'Pinecone', 2600)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(187, 'FAISS', 2200)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(188, 'Hugging Face', 2700)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(189, 'OpenAI API', 2500)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(190, 'Google Gemini', 2500)");

        stmt.addBatch("INSERT INTO books_thiru VALUES(191, 'Data Analytics', 2100)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(192, 'Data Science Advanced', 3000)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(193, 'Power BI', 1800)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(194, 'Tableau', 1900)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(195, 'Apache Spark', 2800)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(196, 'Apache Kafka', 2900)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(197, 'ETL', 2200)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(198, 'Data Engineering', 3300)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(199, 'Apache Airflow', 2600)");
        stmt.addBatch("INSERT INTO books_thiru VALUES(200, 'Snowflake', 3100)");
        
        int[] executeBatch = stmt.executeBatch();
		long endTime = System.currentTimeMillis();
		System.out.println(executeBatch.length+" Records Inserted Successfully");
		System.out.println("Total Time : " + (endTime - startTime)+" ms");

		connection.close();
		stmt.close();

	}

}
