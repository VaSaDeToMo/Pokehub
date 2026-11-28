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

        System.out.println(dbUrl);

        //Creating connection between java n sql
        try {
            Connection con = DriverManager.getConnection(dbUrl, dbUser, dbPass);
            Statement state = con.createStatement();
            ResultSet trainer = state.executeQuery("SELECT * FROM trainer_records");

            /* example of printing
            ResultSet rs = statement.executeQuery("SELECT id, name, salary FROM employees");

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                double salary = rs.getDouble("salary");

                System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary);
             }
             */

            //Flow
            do {
                printMainMenu();
                menuChoice = inpt.nextInt();

                switch (menuChoice) {
                    case 1:
                        printRecordsMenu();
                        optChoice = inpt.nextInt();

                        if (optChoice == 1) {
                            System.out.println("\nView All Records");

                        } else if (optChoice == 2) {
                            do {
                                System.out.println("\nView Specific Record");
                                System.out.println("\nView which record?");
                                System.out.println("[1] Trainer Record Management\n" +
                                        "[2] Event Record Managemet\n" +
                                        "[3] Audience Feedback Record Management\n" +
                                        "[4] Return to Menu\n" +
                                        "Choice: ");
                                optChoice = inpt.nextInt();
                                if (optChoice > 0 && optChoice <= 4) {
                                    switch (optChoice) {
                                        case 1:
                                            viewTrec(con);
                                            break;
                                        case 2:
                                            viewErec(con);
                                            break;
                                        case 3:
                                            viewArec(con, inpt);
                                            break;
                                    }
                                }
                            }while(optChoice != 4);
                        } else {
                            System.out.println("\nInvalid Input");
                        }

                        break;
                    case 2:
                        printReportsMenu();
                        optChoice = inpt.nextInt();

                        if (optChoice == 1) {
                            System.out.println("\nView All Reports");
                        } else if (optChoice == 2) {
                            System.out.println("\nView Specific Report");
                            System.out.println("[1] Trainer Report\n" +
                                    "[2] Performance Report\n" +
                                    "[3] International Report");
                        } else {
                            System.out.println("\nInvalid Input");
                        }
                        break;
                    case 3:
                        System.out.println("\nThank you for using Pokehub! See you again!");
                        break;
                    default:
                        System.out.println("\nInvalid Input");
                }
            } while (menuChoice != 3);
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // FUNCTIONS -----------------------------------------------------
    public static void printMainMenu() {
        System.out.println("\nWelcome to Pokehub!");
        System.out.println("[1] View Records");
        System.out.println("[2] View Reports");
        System.out.println("[3] Exit");
        System.out.print("Choice: ");
    }

    public static void printRecordsMenu() {
        System.out.println("\nView Records");
        System.out.println("[1] View All Records");
        System.out.println("[2] View Specific Record");
        System.out.print("Choice: ");
    }

    public static void printReportsMenu() {
        System.out.println("\nView Reports");
        System.out.println("[1] View All Reports");
        System.out.println("[2] View Specific Report");
        System.out.print("Choice: ");
    }

    // VIEW RECORD -------------------------------------------------------
    public static void viewTrec(Connection con, Scanner inp) {
        //Sam
        int winsFilter;
        char choice;
        String query = "SELECT * FROM trainer_records";

        try{
            Statement state = con.createStatement();

            do {
                ResultSet tr = state.executeQuery(query);
                //System.out.println("\n| License | Event Code | Trainer Name | Wins | Losses | Reg. Year |");
                //System.out.println("---------------------------------------------------------------------");

                while (tr.next()) {
                    int license = tr.getInt("trainer_license");
                    int eventCode = tr.getInt("even_code");
                    String name = tr.getString("trainer_name");
                    int wins = tr.getInt("wins");
                    int losses = tr.getInt("losses");
                    int regYear = tr.getInt("registration_year");

                    System.out.println("| " + license + " | " + eventCode + " | " + name + " | " +
                            wins + " | " + losses + " | " + regYear + " |");
                }

                System.out.print("\nDo you want to filter the table? (Y/N): ");
                choice = inp.next().charAt(0);

                if (choice == 'Y' || choice == 'y') {
                    System.out.print("Enter minimum number of wins to filter: ");
                    winsFilter = inp.nextInt();
                    query = "SELECT * FROM trainer_records WHERE wins >= " + winsFilter;
                }
            } while (choice != 'N' && choice != 'n');
        } catch (Exception e){
            System.out.println(e);
        }
    }

    public static void viewErec(Connection con) {
        //Adam
    }

    public static void viewArec(Connection con, Scanner inp) {
        //Ness
        int rating;
        char choice;
        String query = "SELECT * FROM audience_feedback";
        try{
            Statement state = con.createStatement();

            do{
                ResultSet aud = state.executeQuery(query);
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


                    System.out.println("| " + aid + " | " + nationality + " | " + gender + " | " + age + " | " +
                            mer + " | " + lr + " | " + or + " | " + region + " | " + eid + " |");
                }

                System.out.print("lnDo you want to filter the table? (Y/N): ");
                choice = inp.next().charAt(0);

                if(choice == 'Y' || choice == 'y'){
                    System.out.print("Enter the rating to filter: ");
                    rating = inp.nextInt();
                    query = "SELECT * FROM audience_feedback WHERE rating = " + rating;
                }

            }while(choice != 'N' && choice != 'n');
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    // VIEW REPORT -------------------------------------------------------

    public static void viewTrep(Connection con) {
        //Ness
    }

    public static void viewPrep(Connection con) {
        //Sam
    }

    public static void viewIrep(Connection con) {
        //Adam
    }


}
