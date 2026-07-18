package day05.practical01;

import java.util.Scanner;

public class ModularStudentResultService {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter marks for Subject 1 (0-100): ");
        int m1 = sc.nextInt();
        System.out.print("Enter marks for Subject 2 (0-100): ");
        int m2 = sc.nextInt();
        System.out.print("Enter marks for Subject 3 (0-100): ");
        int m3 = sc.nextInt();
        System.out.print("Enter marks for Subject 4 (0-100): ");
        int m4 = sc.nextInt();
        System.out.print("Enter marks for Subject 5 (0-100): ");
        int m5 = sc.nextInt();

        
        boolean validMarks = m1 >= 0 && m1 <= 100 && m2 >= 0 && m2 <= 100
                && m3 >= 0 && m3 <= 100 && m4 >= 0 && m4 <= 100
                && m5 >= 0 && m5 <= 100;

        if (!validMarks) {
            System.out.println("Invalid input: each subject's marks must be between 0 and 100.");
            sc.close();
            return;
        }

        
        int total = calculateTotal(m1, m2, m3, m4, m5);
        double percentage = calculatePercentage(total, 500);
        boolean passed = isPassed(percentage);

        
        System.out.println();
        System.out.println("STUDENT RESULT");
        System.out.println("Total: " + total);
        System.out.printf("Percentage: %.2f%%%n", percentage);
        System.out.println("Status: " + (passed ? "PASS" : "FAIL"));

        
    }

   
    public static int calculateTotal(int m1, int m2, int m3, int m4, int m5) {
        return m1 + m2 + m3 + m4 + m5;
    }

    
    public static double calculatePercentage(int total, int maxMarks) {
        return (total / (double) maxMarks) * 100;
    }

   
    public static boolean isPassed(double percentage) {
        return percentage >= 40;
    }
}
