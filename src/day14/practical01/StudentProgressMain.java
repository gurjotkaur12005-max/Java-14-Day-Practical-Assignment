package day14.practical01;

import java.util.Scanner;

public class StudentProgressMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number of Students: ");
        int numberOfStudents = sc.nextInt();

        if (numberOfStudents <= 0) {
            System.out.println("Invalid input: number of students must be positive.");
            sc.close();
            return;
        }

        Student[] students = new Student[numberOfStudents];

        for (int i = 0; i < numberOfStudents; i++) {

            System.out.print("Enter Roll Number for Student " + (i + 1) + ": ");
            int rollNumber = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name for Student " + (i + 1) + ": ");
            String name = sc.nextLine();

            int[] marks = new int[5];
            for (int j = 0; j < 5; j++) {
                int value;
                while (true) {
                    System.out.print("Enter Marks " + (j + 1) + " for Student " + (i + 1) + " (0-100): ");
                    value = sc.nextInt();
                    if (value >= 0 && value <= 100) {
                        break;
                    }
                    System.out.println("Invalid input: marks must be between 0 and 100.");
                }
                marks[j] = value;
            }

            int attendance;
            while (true) {
                System.out.print("Enter Attendance for Student " + (i + 1) + " (0-100): ");
                attendance = sc.nextInt();
                if (attendance >= 0 && attendance <= 100) {
                    break;
                }
                System.out.println("Invalid input: attendance must be between 0 and 100.");
            }

            students[i] = new Student(rollNumber, name, marks, attendance);
        }

        System.out.println();
        System.out.println("CLASS REPORT");

        int classTotal = 0;
        int passCount = 0;

        for (int i = 0; i < numberOfStudents; i++) {
            students[i].displayReport();
            classTotal += students[i].calculateTotal();
            if (students[i].getResultStatus().equals("PASS")) {
                passCount++;
            }
        }

        double classAverage = classTotal / (double) (numberOfStudents * 5);

        System.out.println();
        System.out.println("CLASS SUMMARY");
        System.out.printf("Class Average: %.2f%n", classAverage);
        System.out.println("Students Passed: " + passCount + " / " + numberOfStudents);

        sc.close();
    }
}