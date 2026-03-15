class Book {
    String title;
    String author;
    double price;
    boolean availability;

    Book(String title, String author, double price, boolean availability) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.availability = availability;
    }
	
    void borrowBook() {
        if (availability) {
            availability = false;
            System.out.println("You have successfully borrowed the book: " + title);
        } else {
            System.out.println("Sorry, the book \"" + title + "\" is currently not available.");
        }
    }

    void displayBook() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: ₹" + price);
        System.out.println("Available: " + (availability ? "Yes" : "No"));
        System.out.println("----------------------------");
    }

    public static void main(String[] args) {

        Book book1 = new Book("Wings of Fire", "A.P.J. Abdul Kalam", 350.0, true);

        book1.displayBook();

        book1.borrowBook();

        book1.displayBook();

        book1.borrowBook();
    }
}