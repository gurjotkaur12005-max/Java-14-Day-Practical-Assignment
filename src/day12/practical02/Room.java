package day12.practical02;

public class Room {

    int roomNumber;
    String roomType;
    double dailyRate;
    boolean available;

   
    public Room(int roomNumber, String roomType, double dailyRate) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.dailyRate = dailyRate;
        this.available = true; 
    }

    
    public double bookRoom(int days) {
        if (!available) {
            System.out.println("Cannot book: room " + roomNumber + " is not available.");
            return 0;
        }

        double totalAmount = dailyRate * days;
        available = false;

        System.out.println();
        System.out.println("BOOKING DETAILS");
        System.out.println("Room: " + roomNumber + " - " + roomType);
        System.out.println("Days: " + days);
        System.out.printf("Total Amount: Rs. %.2f%n", totalAmount);
        System.out.println("Status: Booked");

        return totalAmount;
    }
}
