package day09.practical02;

import java.util.Scanner;

public class HostelElectricityMatrix {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

      
        int[][] units = new int[4][7];

       
        for (int room = 0; room < 4; room++) {
            for (int day = 0; day < 7; day++) {
                int value;
                while (true) {
                    System.out.print("Enter units for Room " + (room + 1) + ", Day " + (day + 1) + ": ");
                    value = sc.nextInt();
                    if (value >= 0) {
                        break;
                    }
                    System.out.println("Invalid input: units cannot be negative.");
                }
                units[room][day] = value;
            }
        }

        
        int[] roomTotals = new int[4];
        int hostelTotal = 0;

        for (int room = 0; room < 4; room++) {
            int roomSum = 0;
            for (int day = 0; day < 7; day++) {
                roomSum += units[room][day];
            }
            roomTotals[room] = roomSum;
            hostelTotal += roomSum;
        }

      
        System.out.println();
        for (int room = 0; room < 4; room++) {
            System.out.println("Room " + (room + 1) + " Weekly Units: " + roomTotals[room]);
        }

       
        System.out.println("Total Hostel Consumption: " + hostelTotal + " units");

        
    }
}