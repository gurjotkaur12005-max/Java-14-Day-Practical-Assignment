package day10.practical03;

import java.util.Scanner;

public class StudentNameFormatter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

       
        System.out.print("Enter First Name: ");
        String firstName = sc.nextLine();

        System.out.print("Enter Middle Name: ");
        String middleName = sc.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = sc.nextLine();

       
        firstName = firstName.trim();
        middleName = middleName.trim();
        lastName = lastName.trim();

        
        if (firstName.isEmpty() || middleName.isEmpty() || lastName.isEmpty()) {
            System.out.println("Invalid input: first, middle and last name cannot be empty.");
            sc.close();
            return;
        }

        
        String cleanFirst = capitalize(firstName);
        String cleanMiddle = capitalize(middleName);
        String cleanLast = capitalize(lastName);

       
        String fullName = cleanFirst + " " + cleanMiddle + " " + cleanLast;

       
        String initials = cleanFirst.charAt(0) + ". " + cleanMiddle.charAt(0) + ". " + cleanLast;

       
        System.out.println();
        System.out.println("Formatted Name: " + fullName);
        System.out.println("Initial Format: " + initials);

        
    }

    
    public static String capitalize(String word) {
        String lower = word.toLowerCase();
        return Character.toUpperCase(lower.charAt(0)) + lower.substring(1);
    }
}
