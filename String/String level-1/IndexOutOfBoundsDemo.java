import java.util.Scanner;

public class StringIndexOutOfBoundsDemo {

    public static void generateException(String text) {
        System.out.println("Character at invalid index: " 
                + text.charAt(text.length()));   // Invalid index
    }

    public static void handleException(String text) {

        try {
            System.out.println("Character at invalid index: " 
                    + text.charAt(text.length()));   // Invalid index
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Exception caught: " + e);
            System.out.println("Index is out of range for the given string.");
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
        */

        scanner.close();
    }
}
