// HotelManager.java
// This class handles everything in the hotel
// Adding rooms, booking, cancelling, payment
// Think of this as the hotel reception desk
// Author: Kajal Kurmi

import java.util.ArrayList;
import java.util.Scanner;

public class HotelManager {

    // This list holds all the rooms in our hotel
    private ArrayList<Room> rooms = new ArrayList<>();

    // This list holds all the bookings made so far
    private ArrayList<Reservation> reservations = new ArrayList<>();

    // Scanner to read whatever the user types
    private Scanner scanner = new Scanner(System.in);

    // We use this to generate a unique booking ID
    // It increases by 1 every time a new booking is made
    private int bookingIdCounter = 1001;

    // When the hotel system starts, we add some rooms automatically
    // Just like a real hotel already has rooms ready
    public HotelManager() {
        // Adding Standard rooms
        rooms.add(new Room(101, "Standard", 1500));
        rooms.add(new Room(102, "Standard", 1500));
        rooms.add(new Room(103, "Standard", 1500));

        // Adding Deluxe rooms
        rooms.add(new Room(201, "Deluxe", 3000));
        rooms.add(new Room(202, "Deluxe", 3000));
        rooms.add(new Room(203, "Deluxe", 3000));

        // Adding Suite rooms
        rooms.add(new Room(301, "Suite", 6000));
        rooms.add(new Room(302, "Suite", 6000));
        rooms.add(new Room(303, "Suite", 6000));
    }

    // This shows all rooms in the hotel
    // and whether they are available or booked
    public void displayAllRooms() {
        System.out.println("\n===== ALL HOTEL ROOMS =====");
        for (Room room : rooms) {
            room.displayRoom();
        }
    }

    // This shows only the rooms that are free to book
    public void displayAvailableRooms() {
        System.out.println("\n===== AVAILABLE ROOMS =====");
        boolean anyAvailable = false;

        for (Room room : rooms) {
            if (room.isAvailable()) {
                room.displayRoom();
                anyAvailable = true;
            }
        }

        if (!anyAvailable) {
            System.out.println("Sorry, no rooms are available right now!");
        }
    }

    // This lets a guest book a room
    // It asks for their name, room number and how many nights
    public void bookRoom() {
        System.out.println("\n===== BOOK A ROOM =====");

        // First show available rooms so guest can choose
        displayAvailableRooms();

        System.out.print("Enter your name: ");
        String guestName = scanner.nextLine();

        System.out.print("Enter room number you want to book: ");
        int roomNumber = Integer.parseInt(scanner.nextLine());

        // Find the room the guest wants
        Room selectedRoom = null;
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                selectedRoom = room;
                break;
            }
        }

        // Check if room exists
        if (selectedRoom == null) {
            System.out.println("Room not found!");
            return;
        }

        // Check if room is available
        if (!selectedRoom.isAvailable()) {
            System.out.println("Sorry, this room is already booked!");
            return;
        }

        System.out.print("How many nights will you stay? ");
        int nights = Integer.parseInt(scanner.nextLine());

        // Calculate total bill
        double totalAmount = selectedRoom.getPricePerNight() * nights;

        // Create a new reservation with all the details
        Reservation reservation = new Reservation(
                bookingIdCounter++,
                guestName,
                roomNumber,
                selectedRoom.getRoomType(),
                nights,
                totalAmount
        );

        // Add reservation to our list
        reservations.add(reservation);

        // Mark the room as booked so nobody else can book it
        selectedRoom.setAvailable(false);

        System.out.println("\nRoom booked successfully!");
        reservation.displayReservation();
    }

    // This lets a guest cancel their booking
    // by entering their booking ID
    public void cancelReservation() {
        System.out.println("\n===== CANCEL RESERVATION =====");

        System.out.print("Enter your Booking ID: ");
        int bookingId = Integer.parseInt(scanner.nextLine());

        // Find the reservation with this ID
        Reservation foundReservation = null;
        for (Reservation res : reservations) {
            if (res.getBookingId() == bookingId) {
                foundReservation = res;
                break;
            }
        }

        // If no reservation found with this ID
        if (foundReservation == null) {
            System.out.println("No booking found with this ID!");
            return;
        }

        // Find the room and make it available again
        for (Room room : rooms) {
            if (room.getRoomNumber() == foundReservation.getRoomNumber()) {
                room.setAvailable(true);
                break;
            }
        }

        // Remove the reservation from our list
        reservations.remove(foundReservation);

        System.out.println("Reservation cancelled successfully!");
        System.out.println("Room " + foundReservation.getRoomNumber() + " is now available again.");
    }

    // This handles the payment for a booking
    // It simulates a real payment process
    public void makePayment() {
        System.out.println("\n===== PAYMENT =====");

        System.out.print("Enter your Booking ID: ");
        int bookingId = Integer.parseInt(scanner.nextLine());

        // Find the reservation
        Reservation foundReservation = null;
        for (Reservation res : reservations) {
            if (res.getBookingId() == bookingId) {
                foundReservation = res;
                break;
            }
        }

        if (foundReservation == null) {
            System.out.println("No booking found with this ID!");
            return;
        }

        // Check if already paid
        if (foundReservation.isPaid()) {
            System.out.println("This booking is already paid!");
            return;
        }

        System.out.println("Total Amount Due: Rs. " + foundReservation.getTotalAmount());
        System.out.println("\nSelect payment method:");
        System.out.println("1. Cash");
        System.out.println("2. Credit Card");
        System.out.println("3. UPI");
        System.out.print("Choose: ");
        String paymentChoice = scanner.nextLine();

        String paymentMethod = "";
        switch (paymentChoice) {
            case "1" -> paymentMethod = "Cash";
            case "2" -> paymentMethod = "Credit Card";
            case "3" -> paymentMethod = "UPI";
            default -> {
                System.out.println("Invalid payment method!");
                return;
            }
        }

        // Mark the payment as done
        foundReservation.markAsPaid();

        System.out.println("\nPayment of Rs. " + foundReservation.getTotalAmount() +
                " received via " + paymentMethod);
        System.out.println("Thank you for your payment!");
        foundReservation.displayReservation();
    }

    // This shows all the bookings made so far
    public void viewAllReservations() {
        if (reservations.isEmpty()) {
            System.out.println("\nNo reservations made yet!");
            return;
        }

        System.out.println("\n===== ALL RESERVATIONS =====");
        for (Reservation res : reservations) {
            res.displayReservation();
        }
    }
}