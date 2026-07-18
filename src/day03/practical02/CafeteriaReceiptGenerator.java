package day03.practical02;

import java.util.Scanner;


public class CafeteriaReceiptGenerator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

      
        System.out.print("Enter Item Name: ");
        String itemName = sc.nextLine();

        System.out.print("Enter Unit Price: ");
        double unitPrice = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        System.out.print("Enter GST Rate (%): ");
        double gstRate = sc.nextDouble();

        
        boolean validInput = unitPrice > 0 && quantity > 0
                && gstRate >= 0 && gstRate <= 100;

        if (!validInput) {
            System.out.println("Invalid input: unit price and quantity must be positive,");
            System.out.println("and GST rate must be between 0 and 100.");
            sc.close();
            return;
        }

       
        double subtotal = unitPrice * quantity;

        
        double gstAmount = subtotal * gstRate / 100;

        // Calculate grand total
        double grandTotal = subtotal + gstAmount;

       
        System.out.println();
        System.out.println("CAFETERIA RECEIPT");
        System.out.printf("Item: %s%n", itemName);
        System.out.printf("Subtotal: Rs. %.2f%n", subtotal);
        System.out.printf("GST: Rs. %.2f%n", gstAmount);
        System.out.printf("Grand Total: Rs. %.2f%n", grandTotal);

        
    }
}