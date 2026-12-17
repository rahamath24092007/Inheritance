
class LibraryItem {
    int id;
    String title;
    int year;

    static int count = 0;

    // Default constructor
    LibraryItem() {
        id = 0;
        title = "Not Available";
        year = 0;
        count++;
    }

    // Parameterized constructor
    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        count++;
    }

    // Copy constructor
    LibraryItem(LibraryItem item) {
        this.id = item.id;
        this.title = item.title;
        this.year = item.year;
        count++;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }

    double lateFee(int days) {
        return 0;
    }
}

class Book extends LibraryItem {
    String author;
    int pages;

    Book() {
        super();
        author = "Unknown";
        pages = 0;
    }

    Book(int id, String title, int year,
         String author, int pages) {

        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    Book(Book b) {
        super(b);
        this.author = b.author;
        this.pages = b.pages;
    }

    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }

    double lateFee(int days) {
        return days * 2;
    }
}

class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;

    ReferenceBook(int id, String title, int year,
                  String author, int pages,
                  int edition, boolean isRestricted) {

        super(id, title, year, author, pages);
        this.edition = edition;
        this.isRestricted = isRestricted;
    }

    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
    }

    double lateFee(int days) {
        return 0;
    }
}

class Magazine extends LibraryItem {
    int issueNumber;
    String publisher;

    Magazine(int id, String title, int year,
             int issueNumber, String publisher) {

        super(id, title, year);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    Magazine(Magazine m) {
        super(m);
        this.issueNumber = m.issueNumber;
        this.publisher = m.publisher;
    }

    void display() {
        super.display();
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
    }

    double lateFee(int days) {
        return days * 1;
    }
}

public class LibraryDemo {
    public static void main(String[] args) {

        LibraryItem[] items = {
            new Book(101, "Java Programming", 2024,
                     "James", 300),

            new ReferenceBook(102, "DBMS", 2023,
                              "Ravi", 500, 2, true),

            new Magazine(103, "Tech World", 2025,
                         10, "ABC Publications")
        };

        // Placeholder object
        Book b = new Book();

        // Copy existing book
        Book copy = new Book((Book) items[0]);

        for (LibraryItem item : items) {

            System.out.println("\nLibrary Item Details");
            item.display();

            if (item instanceof ReferenceBook) {
                System.out.println("Cannot be borrowed");
                System.out.println("Late Fee: Not Applicable");
            } else {
                System.out.println("Late Fee for 5 days: Rs. "
                                   + item.lateFee(5));
            }
        }

        System.out.println("\nTotal Items Created: " + LibraryItem.count);
    }
}

