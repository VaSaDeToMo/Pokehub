import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class audience_feedback_manager {

    public static void addFeedback(Connection conn, Scanner scanner) throws SQLException {
        System.out.print("Review ID (number): ");
        int reviewId = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Nationality: ");
        String nationality = scanner.nextLine().trim();

        System.out.print("Gender: ");
        String gender = scanner.nextLine().trim();

        System.out.print("Age: ");
        int age = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Match Enjoyment Rating (1-5): ");
        int matchEnjoymentRating = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Location Rating (1-5): ");
        int locationRating = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Overall Rating (1-5): ");
        int overallRating = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Region Name: ");
        String regionName = scanner.nextLine().trim();

        System.out.print("Event Code (number): ");
        int eventCode = Integer.parseInt(scanner.nextLine().trim());

        String sql = "INSERT INTO audience_feedback (review_id, nationality, gender, age, match_enjoyment_rating, location_rating, overall_rating, region_name, event_code) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, reviewId);
        pstmt.setString(2, nationality);
        pstmt.setString(3, gender);
        pstmt.setInt(4, age);
        pstmt.setInt(5, matchEnjoymentRating);
        pstmt.setInt(6, locationRating);
        pstmt.setInt(7, overallRating);
        pstmt.setString(8, regionName);
        pstmt.setInt(9, eventCode);

        pstmt.executeUpdate();
        System.out.println("Audience feedback saved!");
    }

    public static void viewFeedbackByRating(Connection conn, Scanner scanner) throws SQLException {
        System.out.print("Overall Rating (1-5): ");
        int rating = Integer.parseInt(scanner.nextLine().trim());

        String sql = "SELECT * FROM audience_feedback WHERE overall_rating = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, rating);

        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            System.out.println(
                rs.getInt("review_id") + " | " +
                rs.getString("nationality") + " | " +
                rs.getString("gender") + " | " +
                rs.getInt("age") + " | " +
                rs.getInt("match_enjoyment_rating") + " | " +
                rs.getInt("location_rating") + " | " +
                rs.getInt("overall_rating") + " | " +
                rs.getString("region_name") + " | " +
                rs.getInt("event_code")
            );
        }
    }
}