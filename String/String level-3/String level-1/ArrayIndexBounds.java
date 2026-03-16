import java.util.Scanner;

public class ArrayIndexOutOfBoundsDemo {
    public static void generateException(String[] names) {

     
        System.out.println("Accessing invalid index: " + names[names.length]);
    }

  
    public static void handleException(String[] names) {

        try {
            
            System.out.println("Accessing invalid index: " + names[names.length]);
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException caught: " + e);
            System.out.println("Index is outside the bounds of the array.");
        } 
        catch (RuntimeException e) {
            System.out.println("RuntimeException caught: " + e);
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Enter number of names: ");
        int size = scanner.nextInt();
        scanner.nextLine();  

        String[] names = new String[size];

        for (int i = 0; i < size; i++) {
            System.out.print("Enter name " + (i + 1) + ": ");
            names[i] = scanner.nextLine();
        }
        System.out.println("\nCalling method to generate exception:");
        generateException(names);  
        System.out.println("\nCalling method to handle exception:");
        handleException(names);
        

        scanner.close();
    }
}
