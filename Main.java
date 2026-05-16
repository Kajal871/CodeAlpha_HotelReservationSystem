// Main.java
// This is where the program starts
// It shows the menu and lets the user choose what to do
// Author: Kajal Kurmi

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Create the hotel manager object
        // This sets up all the rooms automatically
        HotelManager hotel = new HotelManager();

        // Scanner to read user input
        Scanner scanner = new Scanner(System.in);

        // Welcome message
        System.out.println("+------------------------------------+");
        System.out.println("|     HOTEL RESERVATION SYSTEM      |");
        System.out.println("|          Welcome Guest!            |");
        System.out.println("+------------------------------------+");

        // Keep showing menu until user exits
        boolean running = true;

        while (running) {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. View All Rooms");
            System.out.println("2. View Available Rooms");
            System.out.println("3. Book a Room");
            System.out.println("4. Cancel Reservation");
            System.out.println("5. Make Payment");
            System.out.println("6. View All Reservations");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            // Run the right method based on what user chose
            switch (choice) {
                case "1":
                    // Show all rooms
                    hotel.displayAllRooms();
                    break;

                case "2":
                    // Show only available rooms
                    hotel.displayAvailableRooms();
                    break;

                case "3":
                    // Book a room
                    hotel.bookRoom();
                    break;

                case "4":
                    // Cancel a reservation
                    hotel.cancelReservation();
                    break;

                case "5":
                    // Make payment
                    hotel.makePayment();
                    break;

                case "6":
                    // View all reservations
                    hotel.viewAllReservations();
                    break;

                case "7":
                    // Exit the program
                    System.out.println("\nThank you for using Hotel Reservation System!");
                    System.out.println("Goodbye!");
                    running = false;
                    break;

                default:
                    // User typed something wrong
                    System.out.println("Invalid option! Please choose 1 to 7.");
                    break;
            }
        }

        scanner.close();
    }
}
