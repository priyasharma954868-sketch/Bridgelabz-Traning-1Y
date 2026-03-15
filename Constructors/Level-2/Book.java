
class Book {

    public String ISBN;

    protected String title;

    private String author;

    Book(String ISBN, String title, String author) {
        this.ISBN = ISBN;
        this.title = title;
        this.author = author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    public void displayBookDetails() {
        System.out.println("ISBN: " + ISBN);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("----------------------------");
    }
}

class EBook extends Book {

    double fileSize; 
    EBook(String ISBN, String title, String author, double fileSize) {
        super(ISBN, title, author);
        this.fileSize = fileSize;
    }

    void displayEBookDetails() {
        System.out.println("ISBN: " + ISBN);      
        System.out.println("Title: " + title);    
        System.out.println("Author: " + getAuthor()); 
        System.out.println("File Size: " + fileSize + " MB");
        System.out.println("----------------------------");
    }
}

public class LibrarySystem {
    public static void main(String[] args) {

        Book b1 = new Book("978-1234567890", "Java Programming", "James Gosling");
        b1.displayBookDetails();

        b1.setAuthor("Herbert Schildt");
        System.out.println("Updated Author: " + b1.getAuthor());

        EBook eb1 = new EBook("978-9876543210", "Data Structures", "Mark Allen Weiss", 5.5);
        eb1.displayEBookDetails();
    }
}