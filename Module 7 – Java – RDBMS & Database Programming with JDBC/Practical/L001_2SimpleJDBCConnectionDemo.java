//Demonstrate the process of loading a JDBC driver and establishing a connection.

package java_lab_M_7;

import java.sql.Connection;

import connection.DBConnection;

public class L001_2SimpleJDBCConnectionDemo {
	public static void main(String[] args) {

		try {
			// 1. Load JDBC Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println(" JDBC Driver loaded successfully!");

			// 2. Establish Database Connection
			Connection conn = DBConnection.createConnection();
			System.out.println(" Database connection established!");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
