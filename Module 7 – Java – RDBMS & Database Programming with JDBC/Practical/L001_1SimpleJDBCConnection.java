
//Write a simple Java program to connect to a MySQL database using JDBC.

package java_lab_M_7;

import java.sql.Connection;
import java.sql.DriverManager;

import connection.DBConnection;

public class L001_1SimpleJDBCConnection {
	public static void main(String[] args) {

		try {
			// 1. Load the JDBC driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("JDBC Driver Loaded Successfully!");

			// 2. Establish the connection
			Connection conn = DBConnection.createConnection();
			System.out.println("Connected to the database successfully!");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
