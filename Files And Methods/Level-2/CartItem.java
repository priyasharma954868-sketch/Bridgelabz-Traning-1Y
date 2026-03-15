import java.util.Scanner;

class CartItem {

    String itemName;
    double price;
    int quantity;

    CartItem(String itemName, double price) {
        this.itemName = itemName;
        this.price = price;
        this.quantity = 0; 
    }

    void addItem(int qty) {
        if (qty > 0) {
            quantity += qty;
            System.out.println(qty + " item(s) added to cart.");
        } else {
            System.out.println("Invalid quantity.");
        }
    }

    void removeItem(int qty) {
        if (qty <= 0) {
            System.out.println("Invalid quantity.");
        } else if (qty > quantity) {
            System.out.println("Cannot remove more than available quantity.");
        } else {
            quantity -= qty;
            System.out.println(qty + " item(s) removed from cart.");
        }
    }

    void displayTotalCost() {
        double total = price * quantity;
        System.out.println("\n--- Cart Details ---");
        System.out.println("Item Name : " + itemName);
        System.out.println("Price     : " + price);
        System.out.println("Quantity  : " + quantity);
        System.out.println("Total Cost: " + total);
    }
	
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Item Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Item Price: ");
        double price = sc.nextDouble();

        CartItem cart = new CartItem(name, price);

        int choice;

        do {
            System.out.println("\n--- Shopping Cart Menu ---");
            System.out.println("1. Add Item");
            System.out.println("2. Remove Item");
            System.out.println("3. Display Total Cost");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter quantity to add: ");
                    int addQty = sc.nextInt();
                    cart.addItem(addQty);
                    break;

                case 2:
                    System.out.print("Enter quantity to remove: ");
                    int removeQty = sc.nextInt();
                    cart.removeItem(removeQty);
                    break;

                case 3:
                    cart.displayTotalCost();
                    break;

                case 4:
                    System.out.println("Thank you for shopping!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);

        sc.close();
    }
}