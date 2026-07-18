package day02.practical03;

import java.util.Scanner;

public class OnlineOrderBillCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter Item Price: ");
        double itemPrice = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        System.out.print("Enter Delivery Charge: ");
        double deliveryCharge = sc.nextDouble();

        System.out.print("Enter Discount Percentage: ");
        double discountPercentage = sc.nextDouble();

        
        boolean validInput = itemPrice >= 0 && quantity >= 0
                && deliveryCharge >= 0
                && discountPercentage >= 0 && discountPercentage <= 100;

        if (!validInput) {
            System.out.println("Invalid input: price, quantity and delivery charge must be non-negative,");
            System.out.println("and discount percentage must be between 0 and 100.");
            sc.close();
            return;
        }

        
        double subtotal = itemPrice * quantity;

        
        double discountAmount = subtotal * discountPercentage / 100;

       
        double amountAfterDiscount = subtotal - discountAmount;

        
        double finalAmount = amountAfterDiscount + deliveryCharge;

       
        System.out.println();
        System.out.println("ORDER BILL");
        System.out.printf("Subtotal: Rs. %.2f%n", subtotal);
        System.out.printf("Discount: Rs. %.2f%n", discountAmount);
        System.out.printf("Delivery Charge: Rs. %.2f%n", deliveryCharge);
        System.out.printf("Final Payable Amount: Rs. %.2f%n", finalAmount);

        
    }
}