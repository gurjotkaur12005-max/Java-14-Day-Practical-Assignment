package day06.practical01;

import java.util.Scanner;

public class CourierChargeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.println("Delivery Types: 1 = Local, 2 = Outstation");
        System.out.print("Enter Delivery Type (1 or 2): ");
        int deliveryType = sc.nextInt();

        if (deliveryType != 1 && deliveryType != 2) {
            System.out.println("Invalid input: delivery type must be 1 or 2.");
            sc.close();
            return;
        }

        System.out.print("Enter Weight (kg): ");
        double weight = sc.nextDouble();

        if (weight <= 0) {
            System.out.println("Invalid input: weight must be a positive value.");
            sc.close();
            return;
        }

        double charge;
        String deliveryName;
        double distance = 0;

        if (deliveryType == 1) {
            
            deliveryName = "Local";
            charge = calculateCharge(weight);
        } else {
            System.out.print("Enter Distance (km): ");
            distance = sc.nextDouble();

            if (distance <= 0) {
                System.out.println("Invalid input: distance must be a positive value.");
                sc.close();
                return;
            }

            
            deliveryName = "Outstation";
            charge = calculateCharge(weight, distance);
        }

        
        System.out.println();
        System.out.println("COURIER CHARGE");
        System.out.println("Delivery: " + deliveryName);
        System.out.println("Weight: " + weight + " kg");
        if (deliveryType == 2) {
            System.out.println("Distance: " + (int) distance + " km");
        }
        System.out.printf("Charge: Rs. %.2f%n", charge);

        sc.close();
    }

    
    public static double calculateCharge(double weight) {
        return weight * 30;
    }

    
    public static double calculateCharge(double weight, double distance) {
        return (weight * 50) + (distance * 1);
    }
}
