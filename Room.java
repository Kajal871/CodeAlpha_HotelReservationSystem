// Room.java
// Think of this class as a hotel room's ID card
// It holds all the basic info about one room
// Author: Kajal Kurmi

public class Room {

    // Each room has its own unique number
    private int roomNumber;

    // A room can be Standard, Deluxe or Suite
    private String roomType;

    // How much does it cost to stay one night
    private double pricePerNight;

    // Is this room free to book or already taken?
    // true means available, false means booked
    private boolean isAvailable;

    // When we create a new room, we give it a number,
    // type and price. It starts as available by default.
    public Room(int roomNumber, String roomType, double pricePerNight) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.isAvailable = true;
    }

    // This just prints out all the details of a room
    public void displayRoom() {
        System.out.println("Room Number  : " + roomNumber);
        System.out.println("Room Type    : " + roomType);
        System.out.println("Price/Night  : Rs. " + pricePerNight);
        System.out.println("Status       : " + (isAvailable ? "Available" : "Booked"));
        System.out.println("-----------------------------");
    }

    // Getters
    public int getRoomNumber() { return roomNumber; }
    public String getRoomType() { return roomType; }
    public double getPricePerNight() { return pricePerNight; }
    public boolean isAvailable() { return isAvailable; }

    // This lets us mark a room as booked or available again
    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }
}