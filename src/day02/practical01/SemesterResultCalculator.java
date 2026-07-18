package day02.practical01;

import java.util.Scanner;

public class SemesterResultCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

     
        System.out.print("Enter marks for Subject 1 (0-100): ");
        int subject1 = sc.nextInt();

        System.out.print("Enter marks for Subject 2 (0-100): ");
        int subject2 = sc.nextInt();

        System.out.print("Enter marks for Subject 3 (0-100): ");
        int subject3 = sc.nextInt();

        System.out.print("Enter marks for Subject 4 (0-100): ");
        int subject4 = sc.nextInt();

        System.out.print("Enter marks for Subject 5 (0-100): ");
        int subject5 = sc.nextInt();

        
        boolean validMarks = (subject1 >= 0 && subject1 <= 100)
                && (subject2 >= 0 && subject2 <= 100)
                && (subject3 >= 0 && subject3 <= 100)
                && (subject4 >= 0 && subject4 <= 100)
                && (subject5 >= 0 && subject5 <= 100);

        if (!validMarks) {
            System.out.println("Invalid input: each subject's marks must be between 0 and 100.");
            sc.close();
            return;
        }

       
        int totalMarks = subject1 + subject2 + subject3 + subject4 + subject5;

       
        double percentage = (totalMarks / 500.0) * 100;

       
        boolean isPass = percentage >= 40;

      
        System.out.println();
        System.out.println("SEMESTER RESULT");
        System.out.println("Total Marks: " + totalMarks + " / 500");
        System.out.printf("Percentage: %.2f%%%n", percentage);
        System.out.println("Result: " + (isPass ? "PASS" : "FAIL"));

        
    }
}
