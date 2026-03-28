package Com.Gla.ScenarioBased;

public class ProductApp {
    public static void main(String[] args) {

        Product p1 = new Product(101, "Notebook");
        Product p2 = new ElectronicProduct(102, "Smartphone", "Samsung");

        String keyword = "samsung";

        System.out.println("Product 1 Match: " + p1.isMatch(keyword));
        System.out.println("Product 2 Match: " + p2.isMatch(keyword));
    }
}
