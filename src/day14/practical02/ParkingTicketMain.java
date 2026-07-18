package day14.practical02;

import java.util.Scanner;

public class ParkingTicketMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number of Vehicles: ");
        int numberOfVehicles = sc.nextInt();

        if (numberOfVehicles <= 0) {
            System.out.println("Invalid input: number of vehicles must be positive.");
            sc.close();
            return;
        }

        ParkingTicket[] tickets = new ParkingTicket[numberOfVehicles];
        double totalRevenue = 0;

        for (int i = 0; i < numberOfVehicles; i++) {

            System.out.print("Enter Vehicle Number " + (i + 1) + ": ");
            sc.nextLine();
            String vehicleNumber = sc.nextLine();

            int vehicleType;
            while (true) {
                System.out.print("Enter Vehicle Type (1 = Two-wheeler, 2 = Car): ");
                vehicleType = sc.nextInt();
                if (vehicleType == 1 || vehicleType == 2) {
                    break;
                }
                System.out.println("Invalid input: vehicle type must be 1 or 2.");
            }

            int hours;
            while (true) {
                System.out.print("Enter Parking Hours (1-12): ");
                hours = sc.nextInt();
                if (hours >= 1 && hours <= 12) {
                    break;
                }
                System.out.println("Invalid input: hours must be between 1 and 12.");
            }

            Vehicle vehicle = new Vehicle(vehicleNumber, vehicleType, hours);
            tickets[i] = new ParkingTicket(vehicle);
            totalRevenue += tickets[i].fee;
        }

        System.out.println();
        for (int i = 0; i < numberOfVehicles; i++) {
            tickets[i].displayTicket(i + 1);
        }

        System.out.printf("Total Revenue: Rs. %.0f%n", totalRevenue);

        sc.close();
    }
}