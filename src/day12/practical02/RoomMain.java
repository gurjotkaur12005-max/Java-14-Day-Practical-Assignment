package day12.practical02;

import java.util.Scanner;

public class RoomMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

      
        System.out.print("Enter Room Number: ");
        int roomNumber1 = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Room Type: ");
        String roomType1 = sc.nextLine();
        System.out.print("Enter Daily Rate: ");
        double dailyRate1 = sc.nextDouble();

        if (dailyRate1 <= 0) {
            System.out.println("Invalid input: daily rate must be positive.");
            sc.close();
            return;
        }

        Room room1 = new Room(roomNumber1, roomType1, dailyRate1);

        System.out.print("Enter Stay Days: ");
        int stayDays = sc.nextInt();

        if (stayDays <= 0) {
            System.out.println("Invalid input: stay days must be positive.");
            sc.close();
            return;
        }

        room1.bookRoom(stayDays);

      
        Room room2 = new Room(410, "Standard", 1500);
        room2.bookRoom(2);

        
        room1.bookRoom(1);

        sc.close();
    }
}
