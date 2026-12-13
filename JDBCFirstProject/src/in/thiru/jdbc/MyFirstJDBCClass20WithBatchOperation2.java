package in.thiru.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class MyFirstJDBCClass20WithBatchOperation2 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		String URL = "jdbc:mysql://localhost:3306/myjdbcdb";
		String USER_NAME = "root";
		String PASSWORD = "123456";

		Connection connection = DriverManager.getConnection(URL, USER_NAME, PASSWORD);
		
		String QUERY="INSERT INTO books_thiru VALUES(?, ?, ?)";

		PreparedStatement pstmt = connection.prepareStatement(QUERY);

		long startTime = System.currentTimeMillis();
		
		
		  // RECORD 101
        pstmt.setInt(1, 101);
        pstmt.setString(2, "Java");
        pstmt.setDouble(3, 1500);
        pstmt.addBatch();

        // RECORD 102
        pstmt.setInt(1, 102);
        pstmt.setString(2, "Python");
        pstmt.setDouble(3, 2000);
        pstmt.addBatch();

        // RECORD 103
        pstmt.setInt(1, 103);
        pstmt.setString(2, "SQL");
        pstmt.setDouble(3, 1200);
        pstmt.addBatch();

        // RECORD 104
        pstmt.setInt(1, 104);
        pstmt.setString(2, "Spring Boot");
        pstmt.setDouble(3, 2500);
        pstmt.addBatch();

        // RECORD 105
        pstmt.setInt(1, 105);
        pstmt.setString(2, "Hibernate");
        pstmt.setDouble(3, 1800);
        pstmt.addBatch();

        // RECORD 106
        pstmt.setInt(1, 106);
        pstmt.setString(2, "AI");
        pstmt.setDouble(3, 2800);
        pstmt.addBatch();

        // RECORD 107
        pstmt.setInt(1, 107);
        pstmt.setString(2, "ML");
        pstmt.setDouble(3, 3800);
        pstmt.addBatch();

        // RECORD 108
        pstmt.setInt(1, 108);
        pstmt.setString(2, "Data Science");
        pstmt.setDouble(3, 4800);
        pstmt.addBatch();

        // RECORD 109
        pstmt.setInt(1, 109);
        pstmt.setString(2, "AWS");
        pstmt.setDouble(3, 3000);
        pstmt.addBatch();

        // RECORD 110
        pstmt.setInt(1, 110);
        pstmt.setString(2, "Docker");
        pstmt.setDouble(3, 2200);
        pstmt.addBatch();

        // RECORD 111
        pstmt.setInt(1, 111);
        pstmt.setString(2, "JavaScript");
        pstmt.setDouble(3, 1600);
        pstmt.addBatch();

        // RECORD 112
        pstmt.setInt(1, 112);
        pstmt.setString(2, "React");
        pstmt.setDouble(3, 2200);
        pstmt.addBatch();

        // RECORD 113
        pstmt.setInt(1, 113);
        pstmt.setString(2, "Angular");
        pstmt.setDouble(3, 2400);
        pstmt.addBatch();

        // RECORD 114
        pstmt.setInt(1, 114);
        pstmt.setString(2, "Vue JS");
        pstmt.setDouble(3, 2100);
        pstmt.addBatch();

        // RECORD 115
        pstmt.setInt(1, 115);
        pstmt.setString(2, "Node JS");
        pstmt.setDouble(3, 2300);
        pstmt.addBatch();

        // RECORD 116
        pstmt.setInt(1, 116);
        pstmt.setString(2, "Express JS");
        pstmt.setDouble(3, 1900);
        pstmt.addBatch();

        // RECORD 117
        pstmt.setInt(1, 117);
        pstmt.setString(2, "HTML");
        pstmt.setDouble(3, 800);
        pstmt.addBatch();

        // RECORD 118
        pstmt.setInt(1, 118);
        pstmt.setString(2, "CSS");
        pstmt.setDouble(3, 900);
        pstmt.addBatch();

        // RECORD 119
        pstmt.setInt(1, 119);
        pstmt.setString(2, "Bootstrap");
        pstmt.setDouble(3, 1100);
        pstmt.addBatch();

        // RECORD 120
        pstmt.setInt(1, 120);
        pstmt.setString(2, "TypeScript");
        pstmt.setDouble(3, 1800);
        pstmt.addBatch();

        // RECORD 121
        pstmt.setInt(1, 121);
        pstmt.setString(2, "C Programming");
        pstmt.setDouble(3, 1000);
        pstmt.addBatch();

        // RECORD 122
        pstmt.setInt(1, 122);
        pstmt.setString(2, "C++");
        pstmt.setDouble(3, 1300);
        pstmt.addBatch();

        // RECORD 123
        pstmt.setInt(1, 123);
        pstmt.setString(2, "C Sharp");
        pstmt.setDouble(3, 1500);
        pstmt.addBatch();

        // RECORD 124
        pstmt.setInt(1, 124);
        pstmt.setString(2, "PHP");
        pstmt.setDouble(3, 1400);
        pstmt.addBatch();

        // RECORD 125
        pstmt.setInt(1, 125);
        pstmt.setString(2, "Ruby");
        pstmt.setDouble(3, 1700);
        pstmt.addBatch();

        // RECORD 126
        pstmt.setInt(1, 126);
        pstmt.setString(2, "Go Language");
        pstmt.setDouble(3, 2000);
        pstmt.addBatch();

        // RECORD 127
        pstmt.setInt(1, 127);
        pstmt.setString(2, "Kotlin");
        pstmt.setDouble(3, 1900);
        pstmt.addBatch();

        // RECORD 128
        pstmt.setInt(1, 128);
        pstmt.setString(2, "Swift");
        pstmt.setDouble(3, 2100);
        pstmt.addBatch();

        // RECORD 129
        pstmt.setInt(1, 129);
        pstmt.setString(2, "Rust");
        pstmt.setDouble(3, 2500);
        pstmt.addBatch();

        // RECORD 130
        pstmt.setInt(1, 130);
        pstmt.setString(2, "Scala");
        pstmt.setDouble(3, 2300);
        pstmt.addBatch();

        // RECORD 131
        pstmt.setInt(1, 131);
        pstmt.setString(2, "Spring Framework");
        pstmt.setDouble(3, 2600);
        pstmt.addBatch();

        // RECORD 132
        pstmt.setInt(1, 132);
        pstmt.setString(2, "Spring MVC");
        pstmt.setDouble(3, 2400);
        pstmt.addBatch();

        // RECORD 133
        pstmt.setInt(1, 133);
        pstmt.setString(2, "Spring Security");
        pstmt.setDouble(3, 2700);
        pstmt.addBatch();

        // RECORD 134
        pstmt.setInt(1, 134);
        pstmt.setString(2, "Spring Data JPA");
        pstmt.setDouble(3, 2800);
        pstmt.addBatch();

        // RECORD 135
        pstmt.setInt(1, 135);
        pstmt.setString(2, "Microservices");
        pstmt.setDouble(3, 3200);
        pstmt.addBatch();

        // RECORD 136
        pstmt.setInt(1, 136);
        pstmt.setString(2, "Hibernate ORM");
        pstmt.setDouble(3, 2200);
        pstmt.addBatch();

        // RECORD 137
        pstmt.setInt(1, 137);
        pstmt.setString(2, "JDBC");
        pstmt.setDouble(3, 1200);
        pstmt.addBatch();

        // RECORD 138
        pstmt.setInt(1, 138);
        pstmt.setString(2, "Servlets");
        pstmt.setDouble(3, 1300);
        pstmt.addBatch();

        // RECORD 139
        pstmt.setInt(1, 139);
        pstmt.setString(2, "JSP");
        pstmt.setDouble(3, 1400);
        pstmt.addBatch();

        // RECORD 140
        pstmt.setInt(1, 140);
        pstmt.setString(2, "Java EE");
        pstmt.setDouble(3, 2000);
        pstmt.addBatch();

        // RECORD 141
        pstmt.setInt(1, 141);
        pstmt.setString(2, "MySQL");
        pstmt.setDouble(3, 1800);
        pstmt.addBatch();

        // RECORD 142
        pstmt.setInt(1, 142);
        pstmt.setString(2, "Oracle DB");
        pstmt.setDouble(3, 2400);
        pstmt.addBatch();

        // RECORD 143
        pstmt.setInt(1, 143);
        pstmt.setString(2, "PostgreSQL");
        pstmt.setDouble(3, 2200);
        pstmt.addBatch();

        // RECORD 144
        pstmt.setInt(1, 144);
        pstmt.setString(2, "MongoDB");
        pstmt.setDouble(3, 2100);
        pstmt.addBatch();

        // RECORD 145
        pstmt.setInt(1, 145);
        pstmt.setString(2, "Redis");
        pstmt.setDouble(3, 1700);
        pstmt.addBatch();

        // RECORD 146
        pstmt.setInt(1, 146);
        pstmt.setString(2, "Cassandra");
        pstmt.setDouble(3, 2500);
        pstmt.addBatch();

        // RECORD 147
        pstmt.setInt(1, 147);
        pstmt.setString(2, "DynamoDB");
        pstmt.setDouble(3, 2600);
        pstmt.addBatch();

        // RECORD 148
        pstmt.setInt(1, 148);
        pstmt.setString(2, "SQLite");
        pstmt.setDouble(3, 1000);
        pstmt.addBatch();

        // RECORD 149
        pstmt.setInt(1, 149);
        pstmt.setString(2, "SQL Server");
        pstmt.setDouble(3, 2300);
        pstmt.addBatch();

        // RECORD 150
        pstmt.setInt(1, 150);
        pstmt.setString(2, "MariaDB");
        pstmt.setDouble(3, 1900);
        pstmt.addBatch();

        // RECORD 151
        pstmt.setInt(1, 151);
        pstmt.setString(2, "Data Structures");
        pstmt.setDouble(3, 1800);
        pstmt.addBatch();

        // RECORD 152
        pstmt.setInt(1, 152);
        pstmt.setString(2, "Algorithms");
        pstmt.setDouble(3, 2000);
        pstmt.addBatch();

        // RECORD 153
        pstmt.setInt(1, 153);
        pstmt.setString(2, "Design Patterns");
        pstmt.setDouble(3, 2400);
        pstmt.addBatch();

        // RECORD 154
        pstmt.setInt(1, 154);
        pstmt.setString(2, "System Design");
        pstmt.setDouble(3, 3000);
        pstmt.addBatch();

        // RECORD 155
        pstmt.setInt(1, 155);
        pstmt.setString(2, "Operating Systems");
        pstmt.setDouble(3, 1700);
        pstmt.addBatch();

        // RECORD 156
        pstmt.setInt(1, 156);
        pstmt.setString(2, "Computer Networks");
        pstmt.setDouble(3, 1600);
        pstmt.addBatch();

        // RECORD 157
        pstmt.setInt(1, 157);
        pstmt.setString(2, "DBMS");
        pstmt.setDouble(3, 1500);
        pstmt.addBatch();

        // RECORD 158
        pstmt.setInt(1, 158);
        pstmt.setString(2, "Computer Architecture");
        pstmt.setDouble(3, 1800);
        pstmt.addBatch();

        // RECORD 159
        pstmt.setInt(1, 159);
        pstmt.setString(2, "Software Engineering");
        pstmt.setDouble(3, 1900);
        pstmt.addBatch();

        // RECORD 160
        pstmt.setInt(1, 160);
        pstmt.setString(2, "Cloud Computing");
        pstmt.setDouble(3, 2800);
        pstmt.addBatch();

        // RECORD 161
        pstmt.setInt(1, 161);
        pstmt.setString(2, "AWS Cloud");
        pstmt.setDouble(3, 3000);
        pstmt.addBatch();

        // RECORD 162
        pstmt.setInt(1, 162);
        pstmt.setString(2, "Microsoft Azure");
        pstmt.setDouble(3, 2900);
        pstmt.addBatch();

        // RECORD 163
        pstmt.setInt(1, 163);
        pstmt.setString(2, "Google Cloud");
        pstmt.setDouble(3, 2800);
        pstmt.addBatch();

        // RECORD 164
        pstmt.setInt(1, 164);
        pstmt.setString(2, "Docker Advanced");
        pstmt.setDouble(3, 2200);
        pstmt.addBatch();

        // RECORD 165
        pstmt.setInt(1, 165);
        pstmt.setString(2, "Kubernetes");
        pstmt.setDouble(3, 3200);
        pstmt.addBatch();

        // RECORD 166
        pstmt.setInt(1, 166);
        pstmt.setString(2, "Jenkins");
        pstmt.setDouble(3, 1800);
        pstmt.addBatch();

        // RECORD 167
        pstmt.setInt(1, 167);
        pstmt.setString(2, "Git");
        pstmt.setDouble(3, 900);
        pstmt.addBatch();

        // RECORD 168
        pstmt.setInt(1, 168);
        pstmt.setString(2, "GitHub");
        pstmt.setDouble(3, 1100);
        pstmt.addBatch();

        // RECORD 169
        pstmt.setInt(1, 169);
        pstmt.setString(2, "Maven");
        pstmt.setDouble(3, 1300);
        pstmt.addBatch();

        // RECORD 170
        pstmt.setInt(1, 170);
        pstmt.setString(2, "Gradle");
        pstmt.setDouble(3, 1400);
        pstmt.addBatch();

        // RECORD 171
        pstmt.setInt(1, 171);
        pstmt.setString(2, "Artificial Intelligence");
        pstmt.setDouble(3, 3500);
        pstmt.addBatch();

        // RECORD 172
        pstmt.setInt(1, 172);
        pstmt.setString(2, "Machine Learning");
        pstmt.setDouble(3, 3200);
        pstmt.addBatch();

        // RECORD 173
        pstmt.setInt(1, 173);
        pstmt.setString(2, "Deep Learning");
        pstmt.setDouble(3, 3800);
        pstmt.addBatch();

        // RECORD 174
        pstmt.setInt(1, 174);
        pstmt.setString(2, "Generative AI");
        pstmt.setDouble(3, 4200);
        pstmt.addBatch();

        // RECORD 175
        pstmt.setInt(1, 175);
        pstmt.setString(2, "Agentic AI");
        pstmt.setDouble(3, 4500);
        pstmt.addBatch();

        // RECORD 176
        pstmt.setInt(1, 176);
        pstmt.setString(2, "NLP");
        pstmt.setDouble(3, 3400);
        pstmt.addBatch();

        // RECORD 177
        pstmt.setInt(1, 177);
        pstmt.setString(2, "Computer Vision");
        pstmt.setDouble(3, 3600);
        pstmt.addBatch();

        // RECORD 178
        pstmt.setInt(1, 178);
        pstmt.setString(2, "Neural Networks");
        pstmt.setDouble(3, 3100);
        pstmt.addBatch();

        // RECORD 179
        pstmt.setInt(1, 179);
        pstmt.setString(2, "TensorFlow");
        pstmt.setDouble(3, 2900);
        pstmt.addBatch();

        // RECORD 180
        pstmt.setInt(1, 180);
        pstmt.setString(2, "PyTorch");
        pstmt.setDouble(3, 3000);
        pstmt.addBatch();

        // RECORD 181
        pstmt.setInt(1, 181);
        pstmt.setString(2, "LangChain");
        pstmt.setDouble(3, 2800);
        pstmt.addBatch();

        // RECORD 182
        pstmt.setInt(1, 182);
        pstmt.setString(2, "LangGraph");
        pstmt.setDouble(3, 3200);
        pstmt.addBatch();

        // RECORD 183
        pstmt.setInt(1, 183);
        pstmt.setString(2, "RAG");
        pstmt.setDouble(3, 3000);
        pstmt.addBatch();

        // RECORD 184
        pstmt.setInt(1, 184);
        pstmt.setString(2, "Vector Databases");
        pstmt.setDouble(3, 3100);
        pstmt.addBatch();

        // RECORD 185
        pstmt.setInt(1, 185);
        pstmt.setString(2, "ChromaDB");
        pstmt.setDouble(3, 2400);
        pstmt.addBatch();

        // RECORD 186
        pstmt.setInt(1, 186);
        pstmt.setString(2, "Pinecone");
        pstmt.setDouble(3, 2600);
        pstmt.addBatch();

        // RECORD 187
        pstmt.setInt(1, 187);
        pstmt.setString(2, "FAISS");
        pstmt.setDouble(3, 2200);
        pstmt.addBatch();

        // RECORD 188
        pstmt.setInt(1, 188);
        pstmt.setString(2, "Hugging Face");
        pstmt.setDouble(3, 2700);
        pstmt.addBatch();

        // RECORD 189
        pstmt.setInt(1, 189);
        pstmt.setString(2, "OpenAI API");
        pstmt.setDouble(3, 2500);
        pstmt.addBatch();

        // RECORD 190
        pstmt.setInt(1, 190);
        pstmt.setString(2, "Google Gemini");
        pstmt.setDouble(3, 2500);
        pstmt.addBatch();

        // RECORD 191
        pstmt.setInt(1, 191);
        pstmt.setString(2, "Data Analytics");
        pstmt.setDouble(3, 2100);
        pstmt.addBatch();

        // RECORD 192
        pstmt.setInt(1, 192);
        pstmt.setString(2, "Data Science Advanced");
        pstmt.setDouble(3, 3000);
        pstmt.addBatch();

        // RECORD 193
        pstmt.setInt(1, 193);
        pstmt.setString(2, "Power BI");
        pstmt.setDouble(3, 1800);
        pstmt.addBatch();

        // RECORD 194
        pstmt.setInt(1, 194);
        pstmt.setString(2, "Tableau");
        pstmt.setDouble(3, 1900);
        pstmt.addBatch();

        // RECORD 195
        pstmt.setInt(1, 195);
        pstmt.setString(2, "Apache Spark");
        pstmt.setDouble(3, 2800);
        pstmt.addBatch();

        // RECORD 196
        pstmt.setInt(1, 196);
        pstmt.setString(2, "Apache Kafka");
        pstmt.setDouble(3, 2900);
        pstmt.addBatch();

        // RECORD 197
        pstmt.setInt(1, 197);
        pstmt.setString(2, "ETL");
        pstmt.setDouble(3, 2200);
        pstmt.addBatch();

        // RECORD 198
        pstmt.setInt(1, 198);
        pstmt.setString(2, "Data Engineering");
        pstmt.setDouble(3, 3300);
        pstmt.addBatch();

        // RECORD 199
        pstmt.setInt(1, 199);
        pstmt.setString(2, "Apache Airflow");
        pstmt.setDouble(3, 2600);
        pstmt.addBatch();

        // RECORD 200
        pstmt.setInt(1, 200);
        pstmt.setString(2, "Snowflake");
        pstmt.setDouble(3, 3100);
        pstmt.addBatch();
		
		
	
        
        int[] executeBatch = pstmt.executeBatch();
		long endTime = System.currentTimeMillis();
		System.out.println(executeBatch.length+" Records Inserted Successfully");
		System.out.println("Total Time : " + (endTime - startTime)+" ms");

		connection.close();
		pstmt.close();

	}

}
