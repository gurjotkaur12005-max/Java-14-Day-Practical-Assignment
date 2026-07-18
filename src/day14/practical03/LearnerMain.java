package day14.practical03;

import java.util.Scanner;

public class LearnerMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number of Learners: ");
        int numberOfLearners = sc.nextInt();

        if (numberOfLearners <= 0) {
            System.out.println("Invalid input: number of learners must be positive.");
            sc.close();
            return;
        }

        Learner[] learners = new Learner[numberOfLearners];

        for (int i = 0; i < numberOfLearners; i++) {

            sc.nextLine();
            System.out.print("Enter Learner ID: ");
            String learnerId = sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            double courseFee;
            while (true) {
                System.out.print("Enter Course Fee: ");
                courseFee = sc.nextDouble();
                if (courseFee > 0) {
                    break;
                }
                System.out.println("Invalid input: course fee must be positive.");
            }

            double amountPaid;
            while (true) {
                System.out.print("Enter Amount Paid: ");
                amountPaid = sc.nextDouble();
                if (amountPaid >= 0 && amountPaid <= courseFee) {
                    break;
                }
                System.out.println("Invalid input: amount paid must be between 0 and the course fee.");
            }

            int[] attendance = new int[7];
            for (int j = 0; j < 7; j++) {
                int value;
                while (true) {
                    System.out.print("Enter Attendance for Session " + (j + 1) + " (1 = Present, 0 = Absent): ");
                    value = sc.nextInt();
                    if (value == 0 || value == 1) {
                        break;
                    }
                    System.out.println("Invalid input: please enter only 0 or 1.");
                }
                attendance[j] = value;
            }

            learners[i] = new Learner(learnerId, name, courseFee, amountPaid, attendance);
        }

        for (int i = 0; i < numberOfLearners; i++) {
            learners[i].displayReport();
        }

        sc.close();
    }
}
