package java_lab_M_7;

import java.sql.Connection;
import java.sql.Statement;

import connection.DBConnection;

import java.sql.ResultSet;

public class L004_1JdbcStatementCRUD {
	public static void main(String[] args) {

		try {
			// Step 1: Load MySQL JDBC Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Step 2: Establish Connection
			Connection conn = DBConnection.createConnection();
			Statement stmt = conn.createStatement();

			// === INSERT ===
			String insertQuery = "INSERT INTO patient (id, name, address, email, password, contact, age) "
					+ "VALUES (1, 'John Doe', 'Delhi', 'john@example.com', 'pass123', '9876543210', 30)";
			stmt.executeUpdate(insertQuery);
			System.out.println(" Record Inserted.");

			// === UPDATE ===
			String updateQuery = "UPDATE patient SET address='Mumbai' WHERE id=1";
			stmt.executeUpdate(updateQuery);
			System.out.println(" Record Updated.");

			// === SELECT ===
			String selectQuery = "SELECT * FROM patient";
			ResultSet rs = stmt.executeQuery(selectQuery);
			System.out.println("\n=== Patient Records ===");

			while (rs.next()) {
				System.out.println("ID: " + rs.getInt("id") + ", Name: " + rs.getString("name") + ", Address: "
						+ rs.getString("address") + ", Email: " + rs.getString("email") + ", Contact: "
						+ rs.getString("contact") + ", Age: " + rs.getInt("age"));
			}

			// === DELETE ===
			String deleteQuery = "DELETE FROM patient WHERE id=1";
			stmt.executeUpdate(deleteQuery);
			System.out.println("✅ Record Deleted.");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
