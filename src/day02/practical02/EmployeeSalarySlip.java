package day02.practical02;

import java.util.Scanner;

public class EmployeeSalarySlip {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter Basic Salary: ");
        double basicSalary = sc.nextDouble();

        
        if (basicSalary <= 0) {
            System.out.println("Invalid input: basic salary must be a positive value.");
            sc.close();
            return;
        }

        
        double hra = basicSalary * 20 / 100;
        double da = basicSalary * 10 / 100;
        double pf = basicSalary * 12 / 100;

       
        double grossSalary = basicSalary + hra + da;

       
        double netSalary = grossSalary - pf;

        
        System.out.println();
        System.out.println("SALARY SLIP");
        System.out.printf("Basic Salary: Rs. %.2f%n", basicSalary);
        System.out.printf("HRA (20%%): Rs. %.2f%n", hra);
        System.out.printf("DA (10%%): Rs. %.2f%n", da);
        System.out.printf("PF (12%%): Rs. %.2f%n", pf);
        System.out.printf("Gross Salary: Rs. %.2f%n", grossSalary);
        System.out.printf("Net Salary: Rs. %.2f%n", netSalary);

        
    }
}