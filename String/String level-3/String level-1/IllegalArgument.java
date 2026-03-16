import java.util.Scanner;

public class IllegalArgumentDemo {

    public static void generateException(String text) {

        System.out.println("Substring: " + text.substring(5, 2));
    }

    public static void handleException(String text) {

        try {
            System.out.println("Substring: " + text.substring(5, 2));
        } 
        catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException caught: " + e);
            System.out.println("Start index cannot be greater than end index.");
        } 
        catch (RuntimeException e) {
            System.out.println("RuntimeException caught: " + e);
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = scanner.next();

        System.out.println("\nCalling method to generate exception:");
        generateException(text);   

        System.out.println("\nCalling method to handle exception:");
        handleException(text);

        scanner.close();
    }
}
