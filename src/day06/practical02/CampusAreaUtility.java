package day06.practical02;

import java.util.Scanner;

public class CampusAreaUtility {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

       
        System.out.println("Shapes: 1 = Square, 2 = Rectangle, 3 = Circular Garden");
        System.out.print("Enter Choice (1-3): ");
        int choice = sc.nextInt();

        double calculatedArea;
        String shapeName;

        switch (choice) {
            case 1:
                System.out.print("Enter Side: ");
                double side = sc.nextDouble();
                if (side <= 0) {
                    System.out.println("Invalid input: side must be a positive value.");
                    sc.close();
                    return;
                }
                shapeName = "Square";
               
                calculatedArea = area(side);
                break;

            case 2:
                System.out.print("Enter Length: ");
                double length = sc.nextDouble();
                System.out.print("Enter Width: ");
                double width = sc.nextDouble();
                if (length <= 0 || width <= 0) {
                    System.out.println("Invalid input: length and width must be positive values.");
                    sc.close();
                    return;
                }
                shapeName = "Rectangle";
                calculatedArea = area(length, width);
                break;

            case 3:
                System.out.print("Enter Radius: ");
                int radius = sc.nextInt();
                if (radius <= 0) {
                    System.out.println("Invalid input: radius must be a positive value.");
                    sc.close();
                    return;
                }
                shapeName = "Circular Garden";
                calculatedArea = area(radius);
                break;

            default:
                System.out.println("Invalid choice: please select 1, 2 or 3.");
                sc.close();
                return;
        }

        
        System.out.println();
        System.out.println("AREA RESULT");
        System.out.println("Shape: " + shapeName);
        System.out.printf("Area: %.2f square units%n", calculatedArea);

        sc.close();
    }

   
    public static double area(double side) {
        return side * side;
    }

    
    public static double area(double length, double width) {
        return length * width;
    }

    
    public static double area(int radius) {
        return Math.PI * radius * radius;
    }
}
