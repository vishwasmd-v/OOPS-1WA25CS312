class Book {
    int bookId;
    String title;
    String author;
    double price;

    static int totalBooks = 0;   // shared by all objects

    // Constructor
    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        totalBooks++;
    }

    void display() {
        System.out.println("ID: " + bookId + ", Title: " + title
                + ", Author: " + author + ", Price: " + price);
    }

    // search() by Book ID
    boolean search(int id) {
        return bookId == id;
    }

    // search() by Title (method overloading)
    boolean search(String name) {
        return title.equalsIgnoreCase(name);
    }

    // Returns the costlier book
    Book costlier(Book other) {
        if (this.price > other.price) {
            return this;
        } else {
            return other;
        }
    }
}

public class BookDemo {
    public static void main(String[] args) {
        Book b1 = new Book(101, "Java Complete Reference",
                "Herbert Schildt", 950.0);
        Book b2 = new Book(102, "Introduction to Java", "Daniel Liang", 1200.0);
        Book b3 = new Book(103, "Programming in Java", "Balagurusamy", 650.0);

        Book[] books = {b1, b2, b3};

        System.out.println("--- All Books ---");
        for (Book b : books) {
            b.display();
        }

        System.out.println("\n--- Search by Book ID (102) ---");
        boolean found = false;
        for (Book b : books) {
            if (b.search(102)) {
                b.display();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Book not found");
        }

        System.out.println("\n--- Search by Title (Programming in Java) ---");
        found = false;
        for (Book b : books) {
            if (b.search("Programming in Java")) {
                b.display();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Book not found");
        }

        System.out.println("\n--- Costlier Book (b1 and b2) ---");
        Book costly = b1.costlier(b2);
        costly.display();

        System.out.println("\nTotal books created: " + Book.totalBooks);
    }
}
