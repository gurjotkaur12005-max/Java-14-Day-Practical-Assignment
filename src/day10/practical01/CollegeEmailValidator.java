package day10.practical01;

import java.util.Scanner;

public class CollegeEmailValidator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Required Domain (e.g. @chitkara.edu.in): ");
        String requiredDomain = sc.nextLine();

        
        email = email.trim();
        requiredDomain = requiredDomain.trim();

        boolean isValid = true;
        String reason = "";

        
        int atIndex = email.indexOf('@');

       
        if (atIndex == -1) {
            isValid = false;
            reason = "Missing @ symbol.";
        } else if (atIndex == 0) {
            isValid = false;
            reason = "No characters before @ symbol.";
        } else {
            
            int lastAtIndex = email.lastIndexOf('@');
            if (lastAtIndex != atIndex) {
                isValid = false;
                reason = "Email contains more than one @ symbol.";
            } else if (!email.endsWith(requiredDomain)) {
                
                isValid = false;
                reason = "Email does not end with the required domain.";
            }
        }

       
        System.out.println();
        System.out.println("EMAIL VALIDATION");
        System.out.println("Email: " + email);
        if (isValid) {
            System.out.println("Status: Valid college email");
        } else {
            System.out.println("Status: Invalid college email (" + reason + ")");
        }

        
    }
}