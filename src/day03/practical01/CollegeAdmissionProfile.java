package day03.practical01;

import java.util.Scanner;


public class CollegeAdmissionProfile {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        String rollNumber = sc.nextLine(); 

        System.out.print("Enter Programme: ");
        String programme = sc.nextLine();

        
        System.out.print("Enter Semester (1-8): ");
        int semester = sc.nextInt();
        sc.nextLine(); 

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter City: ");
        String city = sc.nextLine();

        
        boolean validSemester = semester >= 1 && semester <= 8;

        if (!validSemester) {
            System.out.println("Invalid input: semester must be between 1 and 8.");
            sc.close();
            return;
        }

        
        System.out.println();
        System.out.println("ADMISSION PROFILE");
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Programme: " + programme);
        System.out.println("Semester: " + semester);
        System.out.println("Email: " + email);
        System.out.println("City: " + city);

        
    }
}