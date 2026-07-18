package day12.practical03;

import java.util.Scanner;

public class EnrollmentMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

       
        System.out.print("Enter Enrollment ID: ");
        String enrollmentId1 = sc.nextLine();
        System.out.print("Enter Learner Name: ");
        String learnerName1 = sc.nextLine();
        System.out.print("Enter Course Name: ");
        String courseName1 = sc.nextLine();
        System.out.print("Enter Fee: ");
        double fee1 = sc.nextDouble();

        if (fee1 < 0) {
            System.out.println("Invalid input: fee cannot be negative.");
            sc.close();
            return;
        }

     
        Enrollment enrollment1 = new Enrollment(enrollmentId1, learnerName1, courseName1, fee1);

       
        Enrollment enrollment2 = new Enrollment("E102", "Priya", "Python Programming", 15000, "Paid");

     
        enrollment1.displaySummary();
        enrollment2.displaySummary();

        sc.close();
    }
}