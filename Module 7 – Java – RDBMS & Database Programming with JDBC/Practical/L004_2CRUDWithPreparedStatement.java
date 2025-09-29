// Modify the program to use PreparedStatement for parameterized queries.

package java_lab_M_7;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import connection.DBConnection;

public class L004_2CRUDWithPreparedStatement {

	public static void main(String[] args) {

		try {
			// 1. Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// 2. Establish Connection
			Connection conn = DBConnection.createConnection();
			System.out.println(" Database connected successfully!");

			// -------- INSERT --------
			String insertSQL = "INSERT INTO patient (name, address, email, password, contact, age) VALUES (?, ?, ?, ?, ?, ?)";
			PreparedStatement pstInsert = conn.prepareStatement(insertSQL);
			pstInsert.setString(1, "John Doe");
			pstInsert.setString(2, "New York");
			pstInsert.setString(3, "john@example.com");
			pstInsert.setString(4, "secure123");
			pstInsert.setLong(5, 9876543210L);
			pstInsert.setInt(6, 30);
			int rowsInserted = pstInsert.executeUpdate();

			System.out.println("Rows Inserted: " + rowsInserted);

			// -------- UPDATE --------
			String updateSQL = "UPDATE patient SET address=? WHERE email=?";
			PreparedStatement pstUpdate = conn.prepareStatement(updateSQL);
			pstUpdate.setString(1, "California");
			pstUpdate.setString(2, "john@example.com");
			int rowsUpdated = pstUpdate.executeUpdate();

			System.out.println("Rows Updated: " + rowsUpdated);

			// -------- SELECT --------
			String selectSQL = "SELECT * FROM patient WHERE email=?";
			PreparedStatement pstSelect = conn.prepareStatement(selectSQL);
			pstSelect.setString(1, "john@example.com");
			ResultSet rs = pstSelect.executeQuery();
			while (rs.next()) {
				System.out.println("ID: " + rs.getInt("id") + ", Name: " + rs.getString("name") + ", Address: "
						+ rs.getString("address") + ", Email: " + rs.getString("email"));
			}

			// -------- DELETE --------
			String deleteSQL = "DELETE FROM patient WHERE email=?";
			PreparedStatement pstDelete = conn.prepareStatement(deleteSQL);
			pstDelete.setString(1, "john@example.com");
			int rowsDeleted = pstDelete.executeUpdate();
			System.out.println("Rows Deleted: " + rowsDeleted);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
