// Reservation.java
// This class is like a booking receipt
// When someone books a room, all their details
// are stored here as a Reservation object
// Author: Kajal Kurmi

public class Reservation {

    // Unique booking ID for every reservation
    private int bookingId;

    // Name of the person who made the booking
    private String guestName;

    // Which room they booked
    private int roomNumber;

    // What type of room they booked
    private String roomType;

    // How many nights they will stay
    private int numberOfNights;

    // Total amount they need to pay
    private double totalAmount;

    // Whether they have paid or not
    private boolean isPaid;

    // When a new reservation is created, we store
    // all the guest and room details together
    public Reservation(int bookingId, String guestName, int roomNumber,
                       String roomType, int numberOfNights, double totalAmount) {
        this.bookingId = bookingId;
        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.numberOfNights = numberOfNights;
        this.totalAmount = totalAmount;
        this.isPaid = false;
    }

    // This prints out the full booking details
    // just like a hotel gives you a receipt
    public void displayReservation() {
        System.out.println("\n===== BOOKING DETAILS =====");
        System.out.println("Booking ID     : " + bookingId);
        System.out.println("Guest Name     : " + guestName);
        System.out.println("Room Number    : " + roomNumber);
        System.out.println("Room Type      : " + roomType);
        System.out.println("Nights         : " + numberOfNights);
        System.out.println("Total Amount   : Rs. " + totalAmount);
        System.out.println("Payment Status : " + (isPaid ? "Paid" : "Pending"));
        System.out.println("===========================");
    }

    // These getters let other classes read booking details
    public int getBookingId() { return bookingId; }
    public String getGuestName() { return guestName; }
    public int getRoomNumber() { return roomNumber; }
    public String getRoomType() { return roomType; }
    public int getNumberOfNights() { return numberOfNights; }
    public double getTotalAmount() { return totalAmount; }
    public boolean isPaid() { return isPaid; }

    // This marks the payment as done
    public void markAsPaid() {
        isPaid = true;
    }
}
