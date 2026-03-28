package Com.Gla.ScenarioBased;

public class ContactApp {
    public static void main(String[] args) {

        Contact c1 = new Contact("Priya", "9876543210");
        Contact c2 = new BusinessContact("Rahul", "9123456780", "TCS");

        System.out.println("---- Regular Contact ----");
        c1.display();

        System.out.println("\n---- Business Contact ----");
        c2.display();
    }
}

