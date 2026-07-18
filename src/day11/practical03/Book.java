package day11.practical03;

public class Book {

    
    String bookId;
    String title;
    String author;
    boolean issued;

    
    public void setBookDetails(String bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.issued = false; 
    }

   
    public void issueBook() {
        if (issued) {
            System.out.println("Cannot issue: book is already issued.");
            return;
        }
        issued = true;
        System.out.println("Book issued successfully.");
    }

    
    public void returnBook() {
        if (!issued) {
            System.out.println("Cannot return: book is already available.");
            return;
        }
        issued = false;
        System.out.println("Book returned successfully.");
    }

   
    public void displayBook() {
        System.out.println("Book Status: " + (issued ? "Issued" : "Available"));
    }
}