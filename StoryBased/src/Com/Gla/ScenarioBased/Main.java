package Com.Gla.ScenarioBased;

public class Main {
    public static void main(String[] args) {

        Book b1 = new TextBook(101, "Java Programming", 450);
        Book b2 = new Magazine(201, "Tech Monthly", 150);

        b1.display();
        System.out.println("Fine (5 days late): ₹" + b1.calculateFine(5));

        System.out.println("----------------------");

        b2.display();
        System.out.println("Fine (5 days late): ₹" + b2.calculateFine(5));
    }
}





