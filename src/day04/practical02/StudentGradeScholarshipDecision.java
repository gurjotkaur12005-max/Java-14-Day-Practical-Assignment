package day04.practical02;

import java.util.Scanner;

public class StudentGradeScholarshipDecision {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

       
        System.out.print("Enter Percentage: ");
        double percentage = sc.nextDouble();

        System.out.print("Enter Attendance: ");
        double attendance = sc.nextDouble();

     
        if (percentage < 0 || percentage > 100 || attendance < 0 || attendance > 100) {
            System.out.println();
            System.out.println("ACADEMIC DECISION");
            System.out.println("Validation: Rejected - percentage and attendance must be between 0 and 100.");
            sc.close();
            return;
        }

        
        char grade;
        if (percentage >= 85) {
            grade = 'A';
        } else if (percentage >= 75) {
            grade = 'B';
        } else if (percentage >= 60) {
            grade = 'C';
        } else if (percentage >= 40) {
            grade = 'D';
        } else {
            grade = 'F';
        }

       
        boolean scholarshipEligible = (percentage >= 85) && (attendance >= 90);

        
        System.out.println();
        System.out.println("ACADEMIC DECISION");
        System.out.println("Grade: " + grade);
        System.out.println("Scholarship: " + (scholarshipEligible ? "Eligible" : "Not Eligible"));
        System.out.println("Validation: Input accepted");

        
    }
}
