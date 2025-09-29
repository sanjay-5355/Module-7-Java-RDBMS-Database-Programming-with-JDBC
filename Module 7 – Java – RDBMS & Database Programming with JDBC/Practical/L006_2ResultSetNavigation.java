package java_lab_M_7;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import connection.DBConnection;

public class L006_2ResultSetNavigation {

	public static void main(String[] args) {

		try {
			// 1. Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// 2. Establish Connection
			Connection conn = DBConnection.createConnection();
			System.out.println(" Database connected successfully!");

			// 3. Create Statement
			String sql = "SELECT id, name, email FROM patient";
			PreparedStatement stmt = conn.prepareStatement(sql);

			// 4. Execute SELECT query
			ResultSet rs = stmt.executeQuery();

			// 5. Navigate using next()
			System.out.println("\n=== Patient Records ===");
			while (rs.next()) {
				int id = rs.getInt("id"); // fetch "id" column
				String name = rs.getString("name"); // fetch "name"
				String email = rs.getString("email"); // fetch "email"

				System.out.println("ID: " + id + ", Name: " + name + ", Email: " + email);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
