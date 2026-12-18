
class Book {

    // Instance variables
    String isbn;
    String title;
    String author;

    // Static variable
    static int totalBooks = 0;

    // Static block
    static {
        System.out.println("Library Management System is Ready!");
        System.out.println("------------------------------------");
    }

    // Constructor
    Book(String isbn, String title, String author) {

        this.isbn = isbn;
        this.title = title;
        this.author = author;

        // Increment book count
        totalBooks++;
    }

    // Display book details
    void displayDetails() {

        System.out.println("ISBN   : " + isbn);
        System.out.println("Title  : " + title);
        System.out.println("Author : " + author);
        System.out.println("--------------------");
    }

    // Static method
    static void displayTotalBooks() {

        System.out.println("Total Books: " + totalBooks);
    }
}

public class Main {

    public static void main(String[] args) {

        // Creating book objects
        Book b1 = new Book("101", "Java Basics", "James");
        Book b2 = new Book("102", "Python Guide", "Guido");
        Book b3 = new Book("103", "C Programming", "Dennis");

        // Display book details
        b1.displayDetails();
        b2.displayDetails();
        b3.displayDetails();

        // Access total count without creating an object
        Book.displayTotalBooks();
    }
}
