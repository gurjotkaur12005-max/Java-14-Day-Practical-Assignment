package day06.practical03;

import java.util.Scanner;

public class ElectricityConsumptionEstimator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.println("Consumer Types: 1 = Room, 2 = Laboratory");
        System.out.print("Enter Consumer Type (1 or 2): ");
        int consumerType = sc.nextInt();

        if (consumerType != 1 && consumerType != 2) {
            System.out.println("Invalid input: consumer type must be 1 or 2.");
            sc.close();
            return;
        }

        System.out.print("Enter Units Consumed: ");
        int units = sc.nextInt();

        if (units <= 0) {
            System.out.println("Invalid input: units must be a positive value.");
            sc.close();
            return;
        }

        double energyCharge;
        double equipmentCharge = 0;
        double totalCost;
        String typeName;

        if (consumerType == 1) {
            
            typeName = "Room";
            energyCharge = calculateBill(units);
            totalCost = energyCharge;
        } else {
            System.out.print("Enter Fixed Equipment Charge: ");
            equipmentCharge = sc.nextDouble();

            if (equipmentCharge < 0) {
                System.out.println("Invalid input: equipment charge cannot be negative.");
                sc.close();
                return;
            }

           
            typeName = "Laboratory";
            totalCost = calculateBill(units, equipmentCharge);
            energyCharge = units * 6; 
        }

      
        System.out.println();
        System.out.println("ELECTRICITY ESTIMATE");
        System.out.println("Type: " + typeName);
        System.out.printf("Energy Charge: Rs. %.2f%n", energyCharge);
        if (consumerType == 2) {
            System.out.printf("Equipment Charge: Rs. %.2f%n", equipmentCharge);
        }
        System.out.printf("Total Cost: Rs. %.2f%n", totalCost);

        sc.close();
    }

    
    public static double calculateBill(int units) {
        return units * 6;
    }

    
    public static double calculateBill(int units, double equipmentCharge) {
        return (units * 6) + equipmentCharge;
    }
}
