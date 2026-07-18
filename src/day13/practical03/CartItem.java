package day13.practical03;

public class CartItem {

    String itemName;
    double unitPrice;
    int quantity;

    public CartItem(String itemName, double unitPrice, int quantity) {
        this.itemName = itemName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public CartItem updateQuantity(int quantity) {
        this.quantity = quantity;
        return this;
    }

    public double calculateAmount() {
        return this.unitPrice * this.quantity;
    }

    public void displayCartItem() {
        System.out.println();
        System.out.println("CART ITEM");
        System.out.println("Item: " + this.itemName);
        System.out.printf("Unit Price: Rs. %.2f%n", this.unitPrice);
        System.out.println("Updated Quantity: " + this.quantity);
        System.out.printf("Current Total: Rs. %.2f%n", this.calculateAmount());
    }
}