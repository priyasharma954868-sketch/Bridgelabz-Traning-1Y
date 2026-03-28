package Com.Gla.ScenarioBased;

public class Book {

        int bookId;
        String title;
        double price;

        static String libraryName = "City Central Library";

        Book(int bookId, String title, double price) {
            this.bookId = bookId;
            this.title = title;
            this.price = price;
        }

        double calculateFine(int daysLate) {
            return 0;
        }

        void display() {
            System.out.println("Library: " + libraryName);
            System.out.println("Book ID: " + bookId);
            System.out.println("Title: " + title);
            System.out.println("Price: " + price);
        }
    }

    class TextBook extends Book {

        TextBook(int bookId, String title, double price) {
            super(bookId, title, price);
        }

        // Override calculateFine
        @Override
        double calculateFine(int daysLate) {
            return daysLate * 2; // ₹2 per day
        }
    }

    class Magazine extends Book {

        Magazine(int bookId, String title, double price) {
            super(bookId, title, price);
        }

        @Override
        double calculateFine(int daysLate) {
            return daysLate * 5; // ₹5 per day
        }
    }


