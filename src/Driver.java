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
        } catch (SQLException e) {
            System.out.println(e);
        }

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
                        System.out.println("\nView Specific Record");
                        System.out.println("\nView which record?");
                        System.out.println("[1] Trainer Record Management\n" +
                                "[2] Event Record Managemet\n" +
                                "[3] Audience ");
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
    public static void viewTrec(Connection con) {
        //Sam
    }

    public static void viewErec(Connection con) {
        //Adam
    }

    public static void viewArec(Connection con) {
        //Ness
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
