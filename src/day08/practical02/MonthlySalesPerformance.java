package day08.practical02;

import java.util.Scanner;

public class MonthlySalesPerformance {

    public static void main(String[] args) {

        
        double[] sales = new double[12];

       
        readMonthlySales(sales);

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Target Sales: ");
        double target = sc.nextDouble();

        if (target < 0) {
            System.out.println("Invalid input: target cannot be negative.");
            sc.close();
            return;
        }

        
        double annualSales = calculateTotal(sales);
        double averageMonthlySales = calculateAverage(sales);
        int monthsAchievingTarget = countTargetMonths(sales, target);

        
        System.out.println();
        System.out.println("SALES PERFORMANCE");
        System.out.printf("Annual Sales: Rs. %.2f%n", annualSales);
        System.out.printf("Average Monthly Sales: Rs. %.2f%n", averageMonthlySales);
        System.out.println("Months Achieving Target: " + monthsAchievingTarget);

        sc.close();
    }

    
    public static void readMonthlySales(double[] sales) {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < sales.length; i++) {
            double value;
            while (true) {
                System.out.print("Enter Sales for Month " + (i + 1) + ": ");
                value = sc.nextDouble();
                if (value >= 0) {
                    break;
                }
                System.out.println("Invalid input: sales value cannot be negative.");
            }
            sales[i] = value;
        }
    }

    
    public static double calculateTotal(double[] sales) {
        double total = 0;
        for (int i = 0; i < sales.length; i++) {
            total += sales[i];
        }
        return total;
    }

  
    public static double calculateAverage(double[] sales) {
        return calculateTotal(sales) / sales.length;
    }

   
    public static int countTargetMonths(double[] sales, double target) {
        int count = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= target) {
                count++;
            }
        }
        return count;
    }
}