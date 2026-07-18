package day03.practical03;

import java.util.Scanner;


public class TrainingFeedbackSummary {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

      
        System.out.print("Enter Student Name: ");
        String studentName = sc.nextLine();

        System.out.print("Enter Content Rating (1-5): ");
        int contentRating = sc.nextInt();

        System.out.print("Enter Explanation Rating (1-5): ");
        int explanationRating = sc.nextInt();

        System.out.print("Enter Practical Rating (1-5): ");
        int practicalRating = sc.nextInt();

        
        boolean validRatings = (contentRating >= 1 && contentRating <= 5)
                && (explanationRating >= 1 && explanationRating <= 5)
                && (practicalRating >= 1 && practicalRating <= 5);

        if (!validRatings) {
            System.out.println("Invalid input: each rating must be between 1 and 5.");
            sc.close();
            return;
        }

        
        int totalRating = contentRating + explanationRating + practicalRating;

        
        double averageRating = totalRating / 3.0;

        
        System.out.println();
        System.out.println("TRAINING FEEDBACK");
        System.out.println("Content: " + contentRating + "/5");
        System.out.println("Explanation: " + explanationRating + "/5");
        System.out.println("Practical Work: " + practicalRating + "/5");
        System.out.printf("Average Rating: %.2f/5%n", averageRating);

        
    }
}