
//Write a Java program to establish a connection to a database and print a confirmation message upon successful connection.

package java_lab_M_7;

import java.sql.Connection;

import connection.DBConnection;

public class L003_1DatabaseConnectionTest {
	public static void main(String[] args) {

		try {
			// Step 1: Load JDBC Driver (Optional for JDBC 4+, but good practice)
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Step 2: Establish connection
			Connection conn = DBConnection.createConnection();

			// Step 3: Print confirmation message
			if (conn != null) {
				System.out.println(" Successfully connected to the database!");
			}
		} catch (Exception e) {
			System.out.println(" Connection failed!");
			e.printStackTrace();
		}
	}
}
