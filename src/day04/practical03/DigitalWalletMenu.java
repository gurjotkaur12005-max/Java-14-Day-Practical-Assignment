package day04.practical03;

import java.util.Scanner;

public class DigitalWalletMenu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        double balance = 1000.0;
        int choice;

        System.out.println("DIGITAL WALLET");

        
        do {
            System.out.println();
            System.out.println("1. Add Money");
            System.out.println("2. Make Payment");
            System.out.println("3. View Balance");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            
            switch (choice) {
                case 1:
                    System.out.print("Enter Amount to Add: ");
                    double addAmount = sc.nextDouble();
                    if (addAmount <= 0) {
                        System.out.println("Invalid amount: amount to add must be positive.");
                    } else {
                        balance = balance + addAmount;
                        System.out.println("Money added successfully.");
                        System.out.printf("Current Balance: Rs. %.2f%n", balance);
                    }
                    break;

                case 2:
                    System.out.print("Enter Payment Amount: ");
                    double paymentAmount = sc.nextDouble();
                    
                    if (paymentAmount <= 0 || paymentAmount > balance) {
                        System.out.println("Invalid payment: amount must be positive and not exceed balance.");
                    } else {
                        balance = balance - paymentAmount;
                        System.out.println("Payment completed.");
                        System.out.printf("Current Balance: Rs. %.2f%n", balance);
                    }
                    break;

                case 3:
                    System.out.printf("Current Balance: Rs. %.2f%n", balance);
                    break;

                case 4:
                    System.out.println("Thank you.");
                    break;

                default:
                    System.out.println("Invalid choice: please select 1, 2, 3 or 4.");
            }

        } while (choice != 4);

        
    }
}