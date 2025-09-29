
//Write a program that executes a SELECT query and processes the ResultSet to display records from the database.

package java_lab_M_7;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import connection.DBConnection;

public class L006_1SelectWithResultSet {

	public static void main(String[] args) {

		try {
			// 1. Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// 2. Establish Connection
			Connection conn = DBConnection.createConnection();
			System.out.println(" Database connected successfully!");

			// 3. Create a Statement
			String selectSQL = "SELECT * FROM patient";
			Statement stmt = conn.createStatement();

			// 4. Execute Query
			ResultSet rs = stmt.executeQuery(selectSQL);

			// 5. Process ResultSet
			System.out.println("\n=== Patient Records ===");
			while (rs.next()) {
				int id = rs.getInt("id");
				String name = rs.getString("name");
				String address = rs.getString("address");
				String email = rs.getString("email");
				String pass = rs.getString("password");
				long contact = rs.getLong("contact");
				int age = rs.getInt("age");

				System.out.println("ID: " + id + ", Name: " + name + ", Address: " + address + ", Email: " + email
						+ ", Password: " + pass + ", Contact: " + contact + ", Age: " + age);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
