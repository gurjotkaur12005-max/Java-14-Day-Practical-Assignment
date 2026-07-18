package day13.practical02;

import java.util.Scanner;

public class SessionMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Topic: ");
        String topic1 = sc.nextLine();
        System.out.print("Enter Duration: ");
        String duration1 = sc.nextLine();
        System.out.print("Enter Trainer: ");
        String trainer1 = sc.nextLine();
        System.out.print("Enter Room: ");
        String room1 = sc.nextLine();

        if (topic1.trim().isEmpty()) {
            System.out.println("Invalid input: topic cannot be empty.");
            sc.close();
            return;
        }

        Session session1 = new Session(topic1, duration1, trainer1, room1);
        Session session2 = new Session("Java Methods", "1.5 hours");
        Session session3 = new Session("Java Basics");

        session1.displaySession();
        session2.displaySession();
        session3.displaySession();

        sc.close();
    }
}