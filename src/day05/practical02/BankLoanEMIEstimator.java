package day05.practical02;

import java.util.Scanner;

public class BankLoanEMIEstimator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

       
        System.out.print("Enter Principal Amount: ");
        double principal = sc.nextDouble();

        System.out.print("Enter Annual Interest Rate (%): ");
        double annualRate = sc.nextDouble();

        System.out.print("Enter Loan Period in Years: ");
        double years = sc.nextDouble();

        System.out.print("Enter Number of Months: ");
        int months = sc.nextInt();

       
        if (principal <= 0 || annualRate <= 0 || years <= 0 || months <= 0) {
            System.out.println("Invalid input: principal, rate, years and months must all be positive.");
            sc.close();
            return;
        }

       
        double interest = calculateInterest(principal, annualRate, years);
        double totalPayable = calculateTotalPayable(principal, interest);
        double monthlyInstallment = calculateMonthlyInstallment(totalPayable, months);

        
        System.out.println();
        System.out.println("LOAN ESTIMATE");
        System.out.printf("Simple Interest: Rs. %.2f%n", interest);
        System.out.printf("Total Payable: Rs. %.2f%n", totalPayable);
        System.out.printf("Monthly Instalment: Rs. %.2f%n", monthlyInstallment);

        
    }

    
    public static double calculateInterest(double principal, double rate, double years) {
        return (principal * rate * years) / 100;
    }

   
    public static double calculateTotalPayable(double principal, double interest) {
        return principal + interest;
    }

    
    public static double calculateMonthlyInstallment(double totalPayable, int months) {
        return totalPayable / months;
    }
}
