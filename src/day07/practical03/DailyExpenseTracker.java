package day07.practical03;

import java.util.Scanner;

public class DailyExpenseTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        double[] expenses = new double[7];

        
        for (int day = 0; day < 7; day++) {
            double value;
            while (true) {
                System.out.print("Enter expense for Day " + (day + 1) + ": ");
                value = sc.nextDouble();
                if (value >= 0) {
                    break;
                }
                System.out.println("Invalid input: expense cannot be negative.");
            }
            expenses[day] = value;
        }

        
        double budgetLimit;
        while (true) {
            System.out.print("Enter Daily Budget Limit: ");
            budgetLimit = sc.nextDouble();
            if (budgetLimit > 0) {
                break;
            }
            System.out.println("Invalid input: budget limit must be a positive value.");
        }

        
        double totalSpending = 0;
        int daysAboveBudget = 0;

        for (int day = 0; day < 7; day++) {
            totalSpending += expenses[day];
            if (expenses[day] > budgetLimit) {
                daysAboveBudget++;
            }
        }

       
        double averageSpending = totalSpending / 7.0;

        
        System.out.println();
        System.out.println("EXPENSE REPORT");
        for (int day = 0; day < 7; day++) {
            System.out.printf("Day %d: Rs. %.2f%n", (day + 1), expenses[day]);
        }
        System.out.printf("Total Spending: Rs. %.2f%n", totalSpending);
        System.out.printf("Average Daily Spending: Rs. %.2f%n", averageSpending);
        System.out.println("Days Above Budget: " + daysAboveBudget);

        
    }
}
