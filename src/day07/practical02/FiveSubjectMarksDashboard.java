package day07.practical02;

import java.util.Scanner;

public class FiveSubjectMarksDashboard {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

      
        int[] marks = new int[5];

         
        for (int i = 0; i < 5; i++) {
            int value;
            while (true) {
                System.out.print("Enter marks for Subject " + (i + 1) + " (0-100): ");
                value = sc.nextInt();
                if (value >= 0 && value <= 100) {
                    break;
                }
                System.out.println("Invalid input: marks must be between 0 and 100.");
            }
            marks[i] = value;
        }

        
        int total = 0;
        int passedSubjects = 0;
        int failedSubjects = 0;

        for (int i = 0; i < 5; i++) {
            total += marks[i];
            if (marks[i] >= 40) {
                passedSubjects++;
            } else {
                failedSubjects++;
            }
        }

       
        double average = total / 5.0;

       
        System.out.println();
        System.out.println("MARKS DASHBOARD");
        for (int i = 0; i < 5; i++) {
            System.out.println("Subject " + (i + 1) + ": " + marks[i]);
        }
        System.out.println("Total: " + total);
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Passed Subjects: " + passedSubjects);
        System.out.println("Failed Subjects: " + failedSubjects);

        
    }
}