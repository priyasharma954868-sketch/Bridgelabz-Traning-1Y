class Book {

    String title;
    String author;
    double price;

    Book() {
        title = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    void displayDetails() {
        System.out.println("Title  : " + title);
        System.out.println("Author : " + author);
        System.out.println("Price  : " + price);
        System.out.println();
    }

    public static void main(String[] args) {

        Book book1 = new Book();
        System.out.println("Book Created Using Default Constructor:");
        book1.displayDetails();

        Book book2 = new Book("Java Programming", "James Gosling", 599.99);
        System.out.println("Book Created Using Parameterized Constructor:");
        book2.displayDetails();
    }
}