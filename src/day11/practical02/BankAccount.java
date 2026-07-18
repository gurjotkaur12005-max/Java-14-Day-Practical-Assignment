package day11.practical02;

public class BankAccount {

   
    int accountNumber;
    String holderName;
    double balance;

    
    public void openAccount(int accountNumber, String holderName, double openingBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = openingBalance;
    }

    
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit: amount must be positive.");
            return;
        }
        balance += amount;
        System.out.println("Deposit successful.");
    }

   
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal: amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("Invalid withdrawal: insufficient balance.");
            return;
        }
        balance -= amount;
        System.out.println("Withdrawal successful.");
    }

    
    public void displayAccount() {
        System.out.println("ACCOUNT SUMMARY");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder: " + holderName);
        System.out.printf("Final Balance: Rs. %.2f%n", balance);
    }
}