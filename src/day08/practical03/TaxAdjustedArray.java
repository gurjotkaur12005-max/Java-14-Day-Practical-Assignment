package day08.practical03;

import java.util.Scanner;

public class TaxAdjustedArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter Number of Items: ");
        int numberOfItems = sc.nextInt();

        if (numberOfItems <= 0) {
            System.out.println("Invalid input: number of items must be positive.");
            sc.close();
            return;
        }

        double[] prices = new double[numberOfItems];

        for (int i = 0; i < numberOfItems; i++) {
            double value;
            while (true) {
                System.out.print("Enter Price for Item " + (i + 1) + ": ");
                value = sc.nextDouble();
                if (value >= 0) {
                    break;
                }
                System.out.println("Invalid input: price cannot be negative.");
            }
            prices[i] = value;
        }

        System.out.print("Enter GST Percentage: ");
        double gstPercentage = sc.nextDouble();

        if (gstPercentage < 0 || gstPercentage > 100) {
            System.out.println("Invalid input: GST percentage must be between 0 and 100.");
            sc.close();
            return;
        }

       
        double[] adjustedPrices = addTax(prices, gstPercentage);

      
        System.out.println();
        System.out.print("ORIGINAL PRICES: ");
        for (int i = 0; i < prices.length; i++) {
            System.out.printf("%.2f ", prices[i]);
        }
        System.out.println();

        System.out.print("GST-ADJUSTED PRICES: ");
        for (int i = 0; i < adjustedPrices.length; i++) {
            System.out.printf("%.2f ", adjustedPrices[i]);
        }
        System.out.println();

        sc.close();
    }

    
    public static double[] addTax(double[] prices, double taxRate) {
        
        double[] adjusted = new double[prices.length];

       
        for (int i = 0; i < prices.length; i++) {
            adjusted[i] = prices[i] + (prices[i] * taxRate / 100);
        }

        
        return adjusted;
    }
}