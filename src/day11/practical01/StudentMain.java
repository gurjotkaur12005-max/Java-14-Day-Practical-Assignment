package day11.practical01;

import java.util.Scanner;

public class StudentMain {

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
            students[i] = new Student();

            System.out.print("Enter Roll Number for Student " + (i + 1) + ": ");
            int rollNumber = sc.nextInt();

            sc.nextLine(); 
            System.out.print("Enter Name for Student " + (i + 1) + ": ");
            String name = sc.nextLine();

            int marks;
            while (true) {
                System.out.print("Enter Marks for Student " + (i + 1) + " (0-100): ");
                marks = sc.nextInt();
                if (marks >= 0 && marks <= 100) {
                    break;
                }
                System.out.println("Invalid input: marks must be between 0 and 100.");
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

            
            students[i].assignData(rollNumber, name, marks, attendance);
        }

       
        System.out.println();
        System.out.println("STUDENT PROFILES");
        for (int i = 0; i < numberOfStudents; i++) {
            students[i].displayProfile();
        }

        sc.close();
    }
}