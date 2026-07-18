package day08.practical01;

import java.util.Scanner;

public class ClassAttendanceAnalysis {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter Number of Students: ");
        int numberOfStudents = sc.nextInt();

        if (numberOfStudents <= 0) {
            System.out.println("Invalid input: number of students must be positive.");
            sc.close();
            return;
        }

       
        double[] attendance = new double[numberOfStudents];

       
        readAttendance(attendance);

        
        double classAverage = calculateAverage(attendance);
        int shortageCount = countShortage(attendance, 75);

        System.out.println();
        System.out.println("CLASS ATTENDANCE");
        System.out.printf("Class Average: %.2f%%%n", classAverage);
        System.out.println("Students Below 75%: " + shortageCount);

        sc.close();
    }

    
    public static void readAttendance(double[] values) {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < values.length; i++) {
            double value;
            while (true) {
                System.out.print("Enter Attendance % for Student " + (i + 1) + " (0-100): ");
                value = sc.nextDouble();
                if (value >= 0 && value <= 100) {
                    break;
                }
                System.out.println("Invalid input: attendance must be between 0 and 100.");
            }
            values[i] = value;
        }
    }

   
    public static double calculateAverage(double[] values) {
        double total = 0;
        for (int i = 0; i < values.length; i++) {
            total += values[i];
        }
        return total / values.length;
    }

    
    public static int countShortage(double[] values, double limit) {
        int count = 0;
        for (int i = 0; i < values.length; i++) {
            if (values[i] < limit) {
                count++;
            }
        }
        return count;
    }
}
