//Write a Java program that performs the following CRUD operations: 
// Insert a new record.  
// Update an existing record. 
// Select and display records. 
// Delete a record from the database.

package java_lab_M_7;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import connection.DBConnection;

public class L005_1JDBCCRUDExample {

	public static void main(String[] args) {

		try {
			// 1. Load MySQL JDBC Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// 2. Establish Connection
			Connection conn = DBConnection.createConnection();
			System.out.println(" Connected to database successfully!");

			// ========== INSERT ==========
			String insertSQL = "INSERT INTO student (id, name, age) VALUES (?, ?, ?)";
			PreparedStatement pstInsert = conn.prepareStatement(insertSQL);
			pstInsert.setInt(1, 1);
			pstInsert.setString(2, "Alice");
			pstInsert.setInt(3, 20);
			int insertCount = pstInsert.executeUpdate();
			System.out.println("Inserted Records: " + insertCount);

			// ========== UPDATE ==========
			String updateSQL = "UPDATE student SET age=? WHERE id=?";
			PreparedStatement pstUpdate = conn.prepareStatement(updateSQL);
			pstUpdate.setInt(1, 21); // new age
			pstUpdate.setInt(2, 1); // student id
			int updateCount = pstUpdate.executeUpdate();
			System.out.println("Updated Records: " + updateCount);

			// ========== SELECT ==========
			String selectSQL = "SELECT * FROM student";
			PreparedStatement pstSelect = conn.prepareStatement(selectSQL);
			ResultSet rs = pstSelect.executeQuery();
			System.out.println("\n--- Student Records ---");
			while (rs.next()) {
				System.out.println(
						"ID: " + rs.getInt("id") + ", Name: " + rs.getString("name") + ", Age: " + rs.getInt("age"));
			}

			// ========== DELETE ==========
			String deleteSQL = "DELETE FROM student WHERE id=?";
			PreparedStatement pstDelete = conn.prepareStatement(deleteSQL);
			pstDelete.setInt(1, 1);
			int deleteCount = pstDelete.executeUpdate();
			System.out.println("Deleted Records: " + deleteCount);

			System.out.println("\n CRUD operations completed successfully!");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
