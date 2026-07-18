package day04.practical01;

import java.util.Scanner;

public class ParkingFeeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

       
        System.out.println("Vehicle Types: 1 = Two-Wheeler, 2 = Car");

        
        System.out.print("Enter Vehicle Type (1 or 2): ");
        int vehicleType = sc.nextInt();

        System.out.print("Enter Parking Hours (1-12): ");
        int hours = sc.nextInt();

        
        if (vehicleType != 1 && vehicleType != 2) {
            System.out.println("Invalid input: vehicle type must be 1 or 2.");
            sc.close();
            return;
        }

        if (hours < 1 || hours > 12) {
            System.out.println("Invalid input: hours must be between 1 and 12.");
            sc.close();
            return;
        }

        String vehicleName;
        int firstHourRate;
        int additionalHourRate;

       
        switch (vehicleType) {
            case 1:
                vehicleName = "Two-Wheeler";
                firstHourRate = 10;
                additionalHourRate = 5;
                break;
            case 2:
                vehicleName = "Car";
                firstHourRate = 20;
                additionalHourRate = 10;
                break;
            default:
                vehicleName = "";
                firstHourRate = 0;
                additionalHourRate = 0;
        }

        int fee;

        
        if (hours == 1) {
            fee = firstHourRate;
        } else {
            fee = firstHourRate + (hours - 1) * additionalHourRate;
        }

       
        System.out.println();
        System.out.println("PARKING FEE");
        System.out.println("Vehicle: " + vehicleName);
        System.out.println("Hours: " + hours);
        System.out.println("Fee: Rs. " + fee);

        
    }
}
