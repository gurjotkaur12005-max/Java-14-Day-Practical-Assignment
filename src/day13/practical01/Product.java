package day13.practical01;

public class Product {

    String productId;
    String name;
    double price;
    int quantity;

    public Product(String productId, String name, double price, int quantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public double calculateTotalValue() {
        return this.price * this.quantity;
    }

    public void displayProduct() {
        System.out.println();
        System.out.println("PRODUCT BILL");
        System.out.println("Product: " + this.productId + " - " + this.name);
        System.out.printf("Price: Rs. %.2f%n", this.price);
        System.out.println("Quantity: " + this.quantity);
        System.out.printf("Total Value: Rs. %.2f%n", this.calculateTotalValue());
    }
}