package day12.practical01;

import java.util.Scanner;

public class EmployeeMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        

        
        Employee employee1 = new Employee();

        
        System.out.print("Enter Name for Employee 2: ");
        String name2 = sc.nextLine();
        System.out.print("Enter Salary for Employee 2: ");
        double salary2 = sc.nextDouble();

        if (salary2 < 0) {
            System.out.println("Invalid input: salary cannot be negative.");
            sc.close();
            return;
        }
        Employee employee2 = new Employee(name2, salary2);

        
        sc.nextLine();
        System.out.print("Enter ID for Employee 3: ");
        int id3 = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name for Employee 3: ");
        String name3 = sc.nextLine();
        System.out.print("Enter Department for Employee 3: ");
        String department3 = sc.nextLine();
        System.out.print("Enter Salary for Employee 3: ");
        double salary3 = sc.nextDouble();

        if (salary3 < 0) {
            System.out.println("Invalid input: salary cannot be negative.");
            sc.close();
            return;
        }
        Employee employee3 = new Employee(id3, name3, department3, salary3);

        
        System.out.println();
        employee1.displayEmployee(1);
        employee2.displayEmployee(2);
        employee3.displayEmployee(3);

        
    }
}
