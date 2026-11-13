/* 
 * Project: Pokehub - Database Application
 * Members: Moreno, Parado, Vinasoy
 */

//package Pokehub;
// LIBRARIES -----------------------------------------------------
import java.util.Scanner;

public class Driver { 
// MAIN ----------------------------------------------------------
    public static void main(String[] args) {
        //variable
        int menuChoice;
        Scanner inpt = new Scanner(System.in);
        
        //Flow
        do{
            printMainMenu();
            menuChoice = inpt.nextInt();

            switch(menuChoice){
                case 1:
                    System.out.println("\nView Records");
                    break;
                case 2:
                    System.out.println("\nView Reports");
                    break;
                case 3:
                    System.out.println("\nThank you for using Pokehub! See you again!");
                    break;
                default:
                    System.out.println("\nInvalid Input");
            }
        }while(menuChoice != 3);
    }

// FUNCTIONS -----------------------------------------------------
    public static void printMainMenu(){
        System.out.println("\nWelcome to Pokehub!");
        System.out.println("[1] View Records");
        System.out.println("[2] View Reports");
        System.out.println("[3] Exit");
        System.out.print("Choice: ");
    } 

    public static void printRecordsMenu(){
        System.out.println("\nView Records");
        System.out.println("[1] View All Records");
        System.out.println("[2] View Specific Record");
        System.out.print("Choice: "); 
        
        //KAYO BAHALA SA PAG HANDLE NG INPUT NG USER
        if(menuChoice == 1){
            System.out.println("\nView All Records");
        } else if (menuChoice == 2){
            System.out.println("\nView Specific Record");
        } else {
            System.out.println("\nInvalid Input");
        }
    }

    public static void printReportsMenu(){
        System.out.println("\nView Reports");
        System.out.println("[1] View All Reports");
        System.out.println("[2] View Specific Report");
        System.out.print("Choice: ");   

        if(menuChoice == 1){
            System.out.println("\nView All Reports");
        } else if (menuChoice == 2){
            System.out.println("\nView Specific Report");
        } else {
            System.out.println("\nInvalid Input");
        }
    }
}
