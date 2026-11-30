

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class event_manager {

    public static void addEvent(Connection conn, Scanner scanner) throws SQLException {
        System.out.print("Event Code (number): ");
        int code = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Event Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Region Name: ");
        String region = scanner.nextLine().trim();

        System.out.print("Year of Event: ");
        int year = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Status (Finished, Ongoing, Discontinued): ");
        String status = scanner.nextLine().trim();

        String sql = "INSERT INTO events (event_code, event_name, region_name, event_year, status) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, code);
        pstmt.setString(2, name);
        pstmt.setString(3, region);
        pstmt.setInt(4, year);
        pstmt.setString(5, status);

        pstmt.executeUpdate();
        System.out.println("Event saved!");
    }

    public static void viewEventsByRegion(Connection conn, Scanner scanner) throws SQLException {
        System.out.print("Region Name: ");
        String region = scanner.nextLine().trim();

        String sql = "SELECT * FROM events WHERE region_name = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, region);

        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            System.out.println(
                rs.getInt("event_code") + " | " +
                rs.getString("event_name") + " | " +
                rs.getString("region_name") + " | " +
                rs.getInt("event_year") + " | " +
                rs.getString("status")
            );
        }
    }
}