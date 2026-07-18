package day11.practical03;

import java.util.Scanner;

public class BookMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Step 5: Create multiple Book objects
        Book book1 = new Book();
        Book book2 = new Book();

        System.out.print("Enter Book ID: ");
        String bookId = sc.nextLine();
        System.out.print("Enter Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Author: ");
        String author = sc.nextLine();

        book1.setBookDetails(bookId, title, author);
        book2.setBookDetails("B102", "Effective Java", "Joshua Bloch");

        // Step 6: Demonstrate valid and invalid operations on book1
        System.out.println();
        book1.issueBook();
        book1.displayBook();

        System.out.println();
        book1.returnBook();
        book1.displayBook();

        // Demonstrate an invalid operation: returning an already-available book
        System.out.println();
        book1.returnBook();

        // Demonstrate book2 independently (still Available, never issued)
        System.out.println();
        System.out.println("Second Book:");
        book2.displayBook();

        sc.close();
    }
}
