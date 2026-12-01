/*
 * Project: Pokehub - Database Application
 * Members: Moreno, Parado, Vinasoy
 */

//package Pokehub;
// LIBRARIES -----------------------------------------------------

import java.util.Scanner;
import java.sql.*;

public class Driver {
    // MAIN ----------------------------------------------------------
    public static void main(String[] args) {
        //variable
        int menuChoice;
        int optChoice;
        String query = "";
        Scanner inpt = new Scanner(System.in);

        String dbUrl = System.getenv("DATABASE_URL");
        String dbUser = System.getenv("DATABASE_USER");
        String dbPass = System.getenv("DATABASE_PASSWORD");

        //System.out.println(dbUrl);

        //Creating connection between java n sql
        try {
            Connection con = DriverManager.getConnection(dbUrl, dbUser, dbPass);

            //Flow
            do {
                printDivider();
                printMainMenu();
                menuChoice = inpt.nextInt();

                switch (menuChoice) {
                    case 1:
                        do {
                            printDivider();
                            printCRUD();
                            optChoice = inpt.nextInt();

                            int add;
                            switch (optChoice) {
                                case 1:
                                    printDivider();
                                    inpt.nextLine();
                                    System.out.print("\nAdd New Record\n"+
                                                        "Which table should be added a record?\n" +
                                                        "[1] Trainer Record Management\n"+
                                                        "[2] Event Record Management\n" +
                                                        "[3] Audience Feedback Record Management\n"+
                                                        "[4] Return to Main Menu\n" +
                                                        "Choice: ");
                                    add = Integer.parseInt(inpt.nextLine().trim());
                                    if (add == 1) {
                                        printDivider();
                                        System.out.println("\nNew Trainer Record");
                                        trainer_manager.addTrainer(con, inpt);
                                    } else if (add == 2) {
                                        printDivider();
                                        System.out.println("\nNew Event Record");
                                        event_manager.addEvent(con, inpt);
                                    } else if (add == 3) {
                                        printDivider();
                                        System.out.println("\nNew Audience Feedback Record");
                                        audience_feedback_manager.addFeedback(con, inpt);
                                    } else if (add == 4) {
                                        optChoice = 3;
                                    } else {
                                        System.out.println("\nInvalid Input");
                                    }
                                break;

                                case 2:
                                    printDivider();
                                    System.out.print("\nDelete Record\n" +
                                            "Which table should a record be deleted from?\n" +
                                            "[1] Trainer Record Management\n" +
                                            "[2] Event Record Management\n" +
                                            "[3] Audience Feedback Record Management\n" +
                                            "[4] Return to Main Menu\n" +
                                            "Choice: ");
                                    int del = inpt.nextInt();
                                    printDivider();
                                    if (del == 1) {
                                        deleteTrec(con, inpt);
                                    } else if (del == 2) {
                                        deleteErec(con, inpt);
                                    } else if (del == 3) {
                                        deleteArec(con, inpt);
                                    } else if (del == 4) {
                                        optChoice = 3; // exits printCRUD loop back to Main Menu
                                    } else {
                                        printDivider();
                                        System.out.println("\nInvalid Input");
                                        printDivider();
                                    }
                                    break;

                                case 3:
                                    break;

                                default:
                                    printDivider();
                                    System.out.println("\nInvalid Input");
                                    printDivider();
                            }
                        } while(optChoice != 3);
                        break;
                    case 2:
                        do {
                            printDivider();
                            printRecordsMenu();
                            optChoice = inpt.nextInt();

                            if (optChoice == 1) {
                                printDivider();
                                System.out.println("\nView All Records");
                                viewTrec(con,inpt,0);
                                viewErec(con,inpt,0);
                                viewArec(con,inpt,0);
                            } else if (optChoice == 2) {
                                int rec = 0;
                                do {
                                    printDivider();
                                    System.out.println("\nView Specific Record");
                                    System.out.println("View which record?");
                                    System.out.print("[1] Trainer Record Management\n" +
                                            "[2] Event Record Managemet\n" +
                                            "[3] Audience Feedback Record Management\n" +
                                            "[4] Return to Main Menu\n" +
                                            "Choice: ");
                                    rec = inpt.nextInt();

                                        switch (rec) {
                                            case 1:
                                                printDivider();
                                                viewTrec(con, inpt,1);
                                                break;
                                            case 2:
                                                printDivider();
                                                viewErec(con, inpt,1);
                                                break;
                                            case 3:
                                                printDivider();
                                                viewArec(con, inpt,1);
                                                break;
                                            case 4:
                                                optChoice = 3;
                                                break;
                                            default:
                                                printDivider();
                                                System.out.println("\nInvalid Input");
                                                printDivider();
                                                optChoice = 3;
                                        }
                                } while (rec != 4);
                            } else if (optChoice < 1 || optChoice > 4) {
                                printDivider();
                                System.out.println("\nInvalid Input");
                                printDivider();
                            }
                        } while (optChoice != 3);
                        break;
                    case 3:
                        do {
                            printDivider();
                            printReportsMenu();
                            optChoice = inpt.nextInt();

                            if (optChoice == 1) {
                                printDivider();
                                System.out.println("\nView All Reports");
                                viewTrep(con, inpt,0);
                                viewPrep(con, inpt,0);
                                viewIrep(con, inpt,0);

                            } else if (optChoice == 2) {
                                int rep = 0;
                                do {
                                    printDivider();
                                    System.out.println("\nView Specific Report");
                                    System.out.println("View which report?");
                                    System.out.print("[1] Trainer Report\n" +
                                            "[2] Performance Report\n" +
                                            "[3] International Report\n" +
                                            "[4] Return to Main Menu\n"+
                                            "Choice: ");
                                    rep = inpt.nextInt();
                                    if(rep > 0 && rep <= 4) {
                                        switch(rep) {
                                            case 1:
                                                printDivider();
                                                viewTrep(con, inpt,1);
                                                break;
                                            case 2:
                                                printDivider();
                                                viewPrep(con, inpt,1);
                                                break;
                                            case 3:
                                                printDivider();
                                                viewIrep(con, inpt,1);
                                                break;
                                            default:
                                                optChoice = 3;
                                        }
                                    }
                                }while(rep != 4);
                            } else {
                                printDivider();
                                System.out.println("\nInvalid Input");
                                printDivider();
                            }
                        }while(optChoice != 3);
                        break;
                    case 4:
                        printDivider();
                        System.out.println("\nThank you for using Pokehub! See you again!");
                        break;
                    default:
                        printDivider();
                        System.out.println("\nInvalid Input");
                        printDivider();
                }
            } while (menuChoice != 4);
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // FUNCTIONS -----------------------------------------------------
    public static void printMainMenu() {
        System.out.println("\nWelcome to Pokehub!");
        System.out.println("[1] Edit Records ");
        System.out.println("[2] View Records");
        System.out.println("[3] View Reports");
        System.out.println("[4] Exit");
        System.out.print("Choice: ");
    }

    public static void printCRUD() {
        System.out.println("\nChange to record");
        System.out.println("[1] Add a new record");
        System.out.println("[2] Delete a record");
        System.out.println("[3] Back to Main Menu");
        System.out.print("Choice: ");
    }

    public static void printRecordsMenu() {
        System.out.println("\nView Records");
        System.out.println("[1] View All Records");
        System.out.println("[2] View Specific Record");
        System.out.println("[3] Return to Main Menu");
        System.out.print("Choice: ");
    }

    public static void printReportsMenu() {
        System.out.println("\nView Reports");
        System.out.println("[1] View All Reports");
        System.out.println("[2] View Specific Report");
        System.out.println("[3] Return to Main Menu");
        System.out.print("Choice: ");
    }

    public static void printDivider(){
        System.out.println("\n---------------------------------------------------------------------------------------------------------------------------------");
    }

    // VIEW RECORD -------------------------------------------------------
    public static void viewTrec(Connection con, Scanner inp, int type) {
        int winsFilter;
        char choice, exitChoice = '\0';
        String query = "SELECT * FROM trainer_records";
        String row = "| %-15d | %-10d | %-18s | %-6d | %-6d | %-17d |%n";

        try{
            Statement state = con.createStatement();

            do {
                System.out.println("\nView Trainer Record");
                ResultSet tr = state.executeQuery(query);

                System.out.println("-------------------------------------------------------------------------------------------");
                System.out.println("| Trainer License | Event Code | Trainer Name       | Wins   | Losses | Registration Year |");
                System.out.println("-------------------------------------------------------------------------------------------");

                while (tr.next()) {
                    int license = tr.getInt("trainer_license");
                    int eventCode = tr.getInt("event_code");
                    String name = tr.getString("trainer_name");
                    int wins = tr.getInt("wins");
                    int losses = tr.getInt("losses");
                    int regYear = tr.getInt("registration_year");

                    System.out.printf(row, license, eventCode, name, wins, losses, regYear);
                }
                System.out.println("-------------------------------------------------------------------------------------------");

                if(type == 1) {
                    System.out.print("\nDo you wish to filter the table? (Y/N): ");
                    exitChoice = inp.next().charAt(0);
                }
                else{
                    exitChoice = 'N';
                }

                if (exitChoice == 'Y' || exitChoice == 'y') {
                    System.out.print("Enter minimum number of wins to filter (0 to show all): ");
                    winsFilter = inp.nextInt();
                    if (winsFilter > 0) {
                        query = "SELECT * FROM trainer_records WHERE wins >= " + winsFilter;
                    } else {
                        query = "SELECT * FROM trainer_records";
                    }
                }
            } while (exitChoice != 'N' && exitChoice != 'n');
        } catch (Exception e){
            System.out.println(e);
        }
    }

    public static void viewErec(Connection con, Scanner inp, int type) {
        String query = "SELECT * FROM events";
        String row = "| %-10d | %-18s | %-14s | %-10d | %-12s |%n";
        char choice = '\0';
        String region = "";
        boolean isFiltered = false;

        try{
            //Statement state = con.createStatement();
            do{
                System.out.println("\nView Events Record Management");
                //ResultSet aud = state.executeQuery(query);
                PreparedStatement pstmt = con.prepareStatement(query);
                if (isFiltered) {
                    pstmt = con.prepareStatement("SELECT * FROM events WHERE LOWER(region_name) = LOWER(?)");
                    pstmt.setString(1, region);
                }

                else {
                    pstmt = con.prepareStatement("SELECT * FROM events");
                }

                ResultSet aud = pstmt.executeQuery();

                System.out.println("--------------------------------------------------------------------------------\n" +
                                    "| Event Code | Event Name         | Region Name    | Event Year | Status       |\n" +
                                    "--------------------------------------------------------------------------------");
                while (aud.next()) {
                    int code = aud.getInt("event_code");
                    String ename = aud.getString("event_name");
                    String rname = aud.getString("region_name");
                    int yr = aud.getInt("event_year");
                    String status = aud.getString("status");

                    System.out.printf(row, code, ename, rname, yr, status);
                }
                System.out.println("--------------------------------------------------------------------------------");

                if(type == 1) {
                    System.out.print("\nDo you wish to filter the table? (Y/N): ");
                    choice = inp.next().charAt(0);
                    inp.nextLine();
                }
                else{
                    choice = 'N';
                }

                if(choice == 'Y' || choice == 'y'){
                    System.out.print("Enter to filter region: ");
                    region = inp.nextLine();
                    query = "SELECT * FROM events WHERE region_name = ?";
                   switch(region.toLowerCase()){
                        case "kanto":
                        case "johto":
                        case "hoenn":
                        case "sinnoh":
                        case "unova":
                        case "kalos":
                        case "alola":
                        case "galar":
                        case "paldea":
                        case "orange islands":
                            //PreparedStatement pstmt = con.prepareStatement(query);
                            //pstmt.setString(1, region);
                            //ResultSet rs = pstmt.executeQuery();
                            query = "SELECT * FROM events WHERE LOWER(region_name) = LOWER(?)";
                            isFiltered = true;
                            break;
                        default:
                            System.out.println("\nInvalid Input");
                            query = "SELECT * FROM events";
                            isFiltered = false;
                            break;
                    }
                }

            }while(choice != 'N' && choice != 'n');
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public static void viewArec(Connection con, Scanner inp, int type) {
        int rating;
        char choice = '\0';
        String query = "SELECT * FROM audience_feedback";
        String row = "| %-9d | %-11s | %-6s | %-3d | %-22d | %-15d | %-14d | %-11s | %-10d |%n";

        try{
            Statement state = con.createStatement();
            do{
                System.out.println("\nView Audience Feedback");
                ResultSet aud = state.executeQuery(query);

                System.out.println("---------------------------------------------------------------------------------------------------------------------------------\n" +
                                   "| Review ID | Nationality | Gender | Age | Match Enjoyment Rating | Location Rating | Overall Reting | Region Name | Event Code |\n" +
                                   "---------------------------------------------------------------------------------------------------------------------------------");
                while (aud.next()) {
                    int aid = aud.getInt("review_id");
                    String nationality = aud.getString("nationality");
                    String gender = aud.getString("gender");
                    int age = aud.getInt("age");
                    int mer = aud.getInt("match_enjoyment_rating");
                    int lr = aud.getInt("location_rating");
                    int or = aud.getInt("overall_rating");
                    String region = aud.getString("region_name");
                    int eid = aud.getInt("event_code");


                    System.out.printf(row, aid, nationality, gender, age, mer, lr, or, region, eid);
                }
                System.out.println("---------------------------------------------------------------------------------------------------------------------------------");

                if(type == 1) {
                    System.out.print("\nDo you wish to filter the table? (Y/N): ");
                    choice = inp.next().charAt(0);
                }
                else{
                    choice = 'N';
                }


                if(choice == 'Y' || choice == 'y'){
                    System.out.print("Enter the rating to filter overall ratings: ");
                    rating = inp.nextInt();
                    if(rating > 0 && rating <= 5) {
                        query = "SELECT * FROM audience_feedback WHERE overall_rating = " + rating;
                    }
                    else{
                        System.out.println("\nInvalid Input");
                        query = "SELECT * FROM audience_feedback";
                    }
                }

            }while(choice != 'N' && choice != 'n');
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    // VIEW REPORT -------------------------------------------------------

    public static void viewTrep(Connection con, Scanner inp,int type) {
        String query = "";
        int year = 0;
        char exitChoice;
        String row = "| %-15d | %-15s | %-17d | %-11s | %-10d | %-10d |%n";

        try{
            Statement state = con.createStatement();
            do {
                System.out.println("\nView Trainer Reports");
                System.out.print("Enter the year to filter the events: ");
                year = inp.nextInt();
                query = "SELECT * FROM trainer_records JOIN events ON events.event_code = trainer_records.event_code WHERE events.event_year = " + year;

                System.out.println("-------------------------------------------------------------------------------------------------" +
                                    "\n| Trainer License | Trainer Name    | Registration Year | Region Name | Event Year | Event Code |\n"
                                    + "-------------------------------------------------------------------------------------------------");
                ResultSet tr = state.executeQuery(query);
                while (tr.next()) {
                    int license = tr.getInt("trainer_license");
                    String name = tr.getString("trainer_name");
                    int regis = tr.getInt("registration_year");
                    String region = tr.getString("region_name");
                    int yr = tr.getInt("event_year");
                    int eid = tr.getInt("event_code");


                    System.out.printf(row,license, name, regis, region, yr, eid);
                }
                System.out.println("-------------------------------------------------------------------------------------------------");

                if(type == 1) {
                    System.out.print("\nDo you wish to go back to the previous menu? (Y/N): ");
                    exitChoice = inp.next().charAt(0);
                }
                else{
                    exitChoice = 'Y';
                }
            } while (exitChoice != 'Y' && exitChoice != 'y');
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public static void viewPrep(Connection con, Scanner inp, int type) {
        String query = "";
        int year = 0;
        char exitChoice;
        String row = "| %-10d | %-18s | %-10d | %-14.2f | %-14.2f | %-16.2f |%n";

        try {
            Statement state = con.createStatement();
            do {
                System.out.println("\nView Performance Reports");
                System.out.print("Enter year to filter the events: ");

                //if (choice == 'Y' || choice == 'y') {
                year = inp.nextInt();
                query = "SELECT e.event_code, e.event_name, e.event_year, " +
                        "AVG(af.location_rating) AS avg_event, " +
                        "AVG(af.match_enjoyment_rating) AS avg_match, " +
                        "AVG(af.overall_rating) AS avg_general " +
                        "FROM audience_feedback af " +
                        "JOIN events e ON af.event_code = e.event_code " +
                        "WHERE e.event_year = " + year + " " +
                        "GROUP BY e.event_code, e.event_name, e.event_year";

                System.out.println("-----------------------------------------------------------------------------------------------------");
                System.out.println("| Event Code | Event Name         | Event Year | Event Feedback | Match Feedback | General Feedback |");
                System.out.println("-----------------------------------------------------------------------------------------------------");
                ResultSet pr = state.executeQuery(query);

                while (pr.next()) {
                    int eid = pr.getInt("event_code");
                    String ename = pr.getString("event_name");
                    int yr = pr.getInt("event_year");
                    double eventFb = pr.getDouble("avg_event");
                    double matchFb = pr.getDouble("avg_match");
                    double genFb = pr.getDouble("avg_general");

                    System.out.printf(row, eid, ename, yr, eventFb, matchFb, genFb);
                }
                System.out.println("-----------------------------------------------------------------------------------------------------");

                if(type == 1) {
                    System.out.print("\nDo you wish to go back to the previous menu? (Y/N): ");
                    exitChoice = inp.next().charAt(0);
                }
                else{
                    exitChoice = 'Y';
                }
            } while (exitChoice != 'Y' && exitChoice != 'y');
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void viewIrep(Connection con, Scanner inp, int type) {
        String query = "";
        int year = 0;
        char exitChoice;
        String row = "| %-10d | %-18s | %-10d | %-11s | %-17.2f | %-11.2f |%n";

        try {
            Statement state = con.createStatement();
            do {
                System.out.println("\nView International Reports");
                System.out.print("Enter year to filter the audience feedback: ");
                year = inp.nextInt();

                query = "SELECT e.event_code, e.event_name, e.event_year, af.nationality, " +
                        "COUNT(af.nationality) AS viewcount," +
                        "AVG(af.age) AS avg_age " +
                        "FROM audience_feedback af " +
                        "JOIN events e ON af.event_code = e.event_code " +
                        "WHERE e.event_year = " + year + " " +
                        "GROUP BY e.event_code, e.event_name, e.event_year, af.nationality";

                System.out.println("----------------------------------------------------------------------------------------------------");
                System.out.println("| Event Code | Event Name         | Event Year | Nationality | Number of Viewers | Average Age |");
                System.out.println("----------------------------------------------------------------------------------------------------");
                ResultSet ir = state.executeQuery(query);

                while (ir.next()) {
                    int eid = ir.getInt("event_code");
                    String ename = ir.getString("event_name");
                    int yr = ir.getInt("event_year");
                    String nationality = ir.getString("nationality");
                    double view = ir.getDouble("viewcount");
                    double age = ir.getDouble("avg_age");

                    System.out.printf(row, eid, ename, yr, nationality, view, age);
                }
                System.out.println("----------------------------------------------------------------------------------------------------");

                if(type == 1) {
                    System.out.print("\nDo you wish to go back to the previous menu? (Y/N): ");
                    exitChoice = inp.next().charAt(0);
                }
                else{
                    exitChoice = 'Y';
                }
            } while (exitChoice != 'Y' && exitChoice != 'y');
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // DELETE REPORT -------------------------------------------------------

    public static void deleteTrec (Connection con, Scanner inp){
        System.out.print("\nEnter Trainer License to delete: ");
        int license = inp.nextInt();

        String query = "DELETE FROM trainer_records WHERE trainer_license = ?";

        try (PreparedStatement pstmt = con.prepareStatement(query)){
            pstmt.setInt(1, license);
            int rows = pstmt.executeUpdate();

            if (rows > 0){
                System.out.println("Trainer record deleted successfully!");
            }

            else {
                System.out.println("No trainer record found with license " + license + ".");
            }
        } catch (SQLException e) {
            System.out.println("Cannot delete trainer (referenced by another table): " + e.getMessage());
        }
    }

    public static void deleteErec(Connection con, Scanner inp) {
        System.out.print("\nEnter Event Code to delete: ");
        int eventCode = inp.nextInt();

        String query = "DELETE FROM events WHERE event_code = ?";

        try (PreparedStatement pstmt = con.prepareStatement(query)) {
            pstmt.setInt(1, eventCode);
            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Event record deleted successfully!");
            } else {
                System.out.println("No event found with code " + eventCode + ".");
            }
        } catch (SQLException e) {
            System.out.println("Cannot delete event (delete its trainer/feedback records first): " + e.getMessage());
        }
    }

    public static void deleteArec(Connection con, Scanner inp) {
        System.out.println("\nEnter Review ID to delete");
        int reviewId = inp.nextInt();

        String query = "DELETE FROM audience_feedback WHERE review_id = ?";

        try (PreparedStatement pstmt = con.prepareStatement(query)) {
            pstmt.setInt(1, reviewId);
            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Audience feedback record deleted successfully!");
            } else {
                System.out.println("No feedback record found with ID " + reviewId + ".");
            }
        } catch (SQLException e) {
            System.out.println("Error deleting feedback record: " + e.getMessage());
        }
    }
}