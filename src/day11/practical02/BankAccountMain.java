package day11.practical02;

import java.util.Scanner;

public class BankAccountMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        BankAccount account1 = new BankAccount();
        BankAccount account2 = new BankAccount();

        System.out.println("--- Account 1 Setup ---");
        System.out.print("Enter Account Number: ");
        int accNo1 = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Holder Name: ");
        String holder1 = sc.nextLine();
        System.out.print("Enter Opening Balance: ");
        double openingBalance1 = sc.nextDouble();

        account1.openAccount(accNo1, holder1, openingBalance1);

        
        System.out.print("Enter Deposit Amount: ");
        double depositAmount = sc.nextDouble();
        account1.deposit(depositAmount);

        System.out.print("Enter Withdrawal Amount: ");
        double withdrawAmount = sc.nextDouble();
        account1.withdraw(withdrawAmount);

        System.out.println();
        account1.displayAccount();

        System.out.println();
        System.out.println("--- Account 2 Setup ---");
        sc.nextLine();
        System.out.print("Enter Account Number: ");
        int accNo2 = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Holder Name: ");
        String holder2 = sc.nextLine();
        System.out.print("Enter Opening Balance: ");
        double openingBalance2 = sc.nextDouble();

        account2.openAccount(accNo2, holder2, openingBalance2);

        System.out.println();
        account2.displayAccount();

        sc.close();
    }
}