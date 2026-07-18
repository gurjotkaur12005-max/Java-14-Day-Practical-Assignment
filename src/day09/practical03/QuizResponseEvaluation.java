package day09.practical03;

import java.util.Scanner;

public class QuizResponseEvaluation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final int TOTAL_QUESTIONS = 10;

        
        char[] answerKey = new char[TOTAL_QUESTIONS];

        System.out.println("Enter the Answer Key (10 letters, A-D):");
        for (int i = 0; i < TOTAL_QUESTIONS; i++) {
            char value;
            while (true) {
                System.out.print("Answer for Question " + (i + 1) + ": ");
                value = Character.toUpperCase(sc.next().charAt(0));
                if (value == 'A' || value == 'B' || value == 'C' || value == 'D') {
                    break;
                }
                System.out.println("Invalid input: answer key must be A, B, C or D.");
            }
            answerKey[i] = value;
        }

        
        char[] responses = new char[TOTAL_QUESTIONS];

       
        System.out.println("Enter Student Responses (A-D, or X for unattempted):");
        for (int i = 0; i < TOTAL_QUESTIONS; i++) {
            char value;
            while (true) {
                System.out.print("Response for Question " + (i + 1) + ": ");
                value = Character.toUpperCase(sc.next().charAt(0));
                if (value == 'A' || value == 'B' || value == 'C' || value == 'D' || value == 'X') {
                    break;
                }
                System.out.println("Invalid input: response must be A, B, C, D or X.");
            }
            responses[i] = value;
        }

        
        int correct = 0;
        int incorrect = 0;
        int unattempted = 0;

        for (int i = 0; i < TOTAL_QUESTIONS; i++) {
            if (responses[i] == 'X') {
                unattempted++;
            } else if (responses[i] == answerKey[i]) {
                correct++;
            } else {
                incorrect++;
            }
        }

      
        System.out.println();
        System.out.println("QUIZ RESULT");
        System.out.println("Correct Answers: " + correct);
        System.out.println("Incorrect Answers: " + incorrect);
        System.out.println("Unattempted: " + unattempted);

        
    }
}