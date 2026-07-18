package day13.practical03;

import java.util.Scanner;

public class CartItemMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Item Name: ");
        String itemName = sc.nextLine();
        System.out.print("Enter Unit Price: ");
        double unitPrice = sc.nextDouble();
        System.out.print("Enter Initial Quantity: ");
        int initialQuantity = sc.nextInt();

        if (unitPrice <= 0 || initialQuantity <= 0) {
            System.out.println("Invalid input: unit price and quantity must be positive.");
            sc.close();
            return;
        }

        CartItem cartItem = new CartItem(itemName, unitPrice, initialQuantity);

        System.out.print("Enter Updated Quantity: ");
        int updatedQuantity = sc.nextInt();

        if (updatedQuantity <= 0) {
            System.out.println("Invalid input: updated quantity must be positive.");
            sc.close();
            return;
        }

        double finalAmount = cartItem.updateQuantity(updatedQuantity).calculateAmount();

        cartItem.displayCartItem();
        System.out.println("Chained Call Result - Amount: Rs. " + finalAmount);

        sc.close();
    }
}