package day09.practical01;

import java.util.Scanner;

public class InternalAssessmentSummary {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        int[][] marks = new int[5][3];

       
        for (int student = 0; student < 5; student++) {
            for (int assessment = 0; assessment < 3; assessment++) {
                int value;
                while (true) {
                    System.out.print("Enter marks for Student " + (student + 1)
                            + ", Assessment " + (assessment + 1) + " (0-100): ");
                    value = sc.nextInt();
                    if (value >= 0 && value <= 100) {
                        break;
                    }
                    System.out.println("Invalid input: marks must be between 0 and 100.");
                }
                marks[student][assessment] = value;
            }
        }

       
        System.out.println();
        for (int student = 0; student < 5; student++) {

            
            int total = 0;

           
            for (int assessment = 0; assessment < 3; assessment++) {
                total += marks[student][assessment];
            }

           
            double average = total / 3.0;

            System.out.printf("Student %d: Total %d, Average %.2f%n", (student + 1), total, average);
        }

        
    }
}