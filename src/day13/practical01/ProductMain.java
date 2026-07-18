package day13.practical01;

import java.util.Scanner;

public class ProductMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Product ID: ");
        String productId1 = sc.nextLine();
        System.out.print("Enter Name: ");
        String name1 = sc.nextLine();
        System.out.print("Enter Price: ");
        double price1 = sc.nextDouble();
        System.out.print("Enter Quantity: ");
        int quantity1 = sc.nextInt();

        if (price1 <= 0 || quantity1 <= 0) {
            System.out.println("Invalid input: price and quantity must be positive.");
            sc.close();
            return;
        }

        Product product1 = new Product(productId1, name1, price1, quantity1);
        Product product2 = new Product("P102", "Mouse", 450, 5);

        product1.displayProduct();
        product2.displayProduct();

        sc.close();
    }
}