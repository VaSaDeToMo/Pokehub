import java.sql.Connection; 
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException; 
import java.util.Scanner; 

public class trainer_manager {


    public static void addTrainer(Connection conn, Scanner scanner) throws SQLException {
        System.out.print("Trainer License (number): ");
        int trainerLicense = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Event Code (number): ");
        int eventCode = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Trainer Name: ");
        String trainerName = scanner.nextLine().trim();

        System.out.print("Wins: ");
        int wins = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Losses: ");
        int losses = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Registration Year: ");
        int registrationYear = Integer.parseInt(scanner.nextLine().trim());

        String sql = "INSERT INTO trainer_records (trainer_license, event_code, trainer_name, wins, losses, registration_year) VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, trainerLicense);
        pstmt.setInt(2, eventCode);
        pstmt.setString(3, trainerName);
        pstmt.setInt(4, wins);
        pstmt.setInt(5, losses);
        pstmt.setInt(6, registrationYear);

        pstmt.executeUpdate();
        System.out.println("Trainer record saved!");
    }

    public static void viewTrainersByMinWins(Connection conn, Scanner scanner) throws SQLException {
        System.out.print("Minimum Wins: ");
        int minWins = Integer.parseInt(scanner.nextLine().trim());

        String sql = "SELECT * FROM trainer_records WHERE wins >= ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, minWins);

        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            System.out.println(
                rs.getInt("trainer_license") + " | " +
                rs.getInt("event_code") + " | " +
                rs.getString("trainer_name") + " | " +
                rs.getInt("wins") + " | " +
                rs.getInt("losses") + " | " +
                rs.getInt("registration_year")
            );
        }
    }
}