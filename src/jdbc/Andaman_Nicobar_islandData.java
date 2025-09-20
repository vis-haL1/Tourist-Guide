package jdbc;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.sql.*;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class Andaman_Nicobar_islandData extends JFrame {

	private JTextArea textArea;

	public Andaman_Nicobar_islandData(String placeName) {
		setTitle(placeName);
		setSize(600, 400);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		textArea = new JTextArea(20, 40);
		textArea.setEditable(false);

// Better background and text color
		textArea.setBackground(new Color(224, 255, 255)); // Light cyan
		textArea.setForeground(new Color(30, 30, 30));    // Dark gray text for readability

// Increase font size
		textArea.setFont(new Font("Arial", Font.BOLD, 22)); // Larger, bold font

// Optional: make text wrap nicely
		textArea.setLineWrap(true);
		textArea.setWrapStyleWord(true);

		JScrollPane scrollPane = new JScrollPane(textArea);
		add(scrollPane, BorderLayout.CENTER);

		fetchAndDisplayData(placeName);

		setLocationRelativeTo(null); // Center the window
	}

	private void fetchAndDisplayData(String placeName) {
		String dbUrl = "jdbc:mysql://localhost:3306/Andaman_Nicobar_Island";
		String dbUsername = "root";
		String dbPassword = "Vishal@121";

		try (Connection connection = DriverManager.getConnection(dbUrl, dbUsername, dbPassword)) {

			// Step 1: Fetch tourist spot info using place_name
			String query = "SELECT * FROM tourist_spots WHERE place_name = ?";
			PreparedStatement stmt = connection.prepareStatement(query);
			stmt.setString(1, placeName);
			ResultSet rs = stmt.executeQuery();

			if (!rs.next()) {
				JOptionPane.showMessageDialog(this, "Place not found in database!", "Error", JOptionPane.ERROR_MESSAGE);
				return;
			}

			StringBuilder data = new StringBuilder();
			do {
				data.append("--------------------------------------------------------------------\n");
				data.append("Place Name: ").append(rs.getString("place_name")).append("\n");
				data.append("Nearest Railway Station: ").append(rs.getString("nearest_railway_station")).append("\n");
				data.append("Distance From Nearest Railway Station: ").append(rs.getString("distance_from_nearest_railway_station")).append("\n");
				data.append("Best Time To Visit: ").append(rs.getString("best_time_to_visit")).append("\n");
				data.append("Recommended Activities: ").append(rs.getString("adventures")).append("\n");
				data.append("Entry Fee: ").append(rs.getString("entry_ticket_price")).append("\n");
				data.append("Essentials to be carried: ").append(rs.getString("essentials")).append("\n");
				data.append("Opening Time: ").append(rs.getString("opening_time")).append("\n");
				data.append("Closing Time: ").append(rs.getString("closing_time")).append("\n");
				data.append("--------------------------------------------------------------------\n");
			} while (rs.next());

			textArea.setText(data.toString());

			rs.close();
			stmt.close();

		} catch (SQLException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Error fetching data from the database.", "Error", JOptionPane.ERROR_MESSAGE);
		}
	}
}
