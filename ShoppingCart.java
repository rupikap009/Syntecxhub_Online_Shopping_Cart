import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ShoppingCart {

    // HashMaps to store item quantities and prices
    static HashMap<String, Integer> cart = new HashMap<>();
    static HashMap<String, Double> priceMap = new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println(" Welcome to Online Shopping Cart ");
        System.out.println("================================");

        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Add Item to Cart");
            System.out.println("2. View Cart");
            System.out.println("3. Update Item Quantity");
            System.out.println("4. Remove Item");
            System.out.println("5. Calculate Total Price");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\n--- Add Item ---");
                    addItem();
                    break;

                case 2:
                    System.out.println("\n--- Your Cart ---");
                    viewCart();
                    break;

                case 3:
                    System.out.println("\n--- Update Quantity ---");
                    updateItem();
                    break;

                case 4:
                    System.out.println("\n--- Remove Item ---");
                    removeItem();
                    break;

                case 5:
                    System.out.println("\n--- Total Price ---");
                    calculateTotal();
                    break;

                case 6:
                    System.out.println("\nThank you for shopping with us!");
                    System.out.println("Program exited successfully.");
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    // Add item to cart
    static void addItem() {
        sc.nextLine(); // clear buffer

        System.out.print("Enter item name: ");
        String item = sc.nextLine();

        System.out.print("Enter item price: ");
        double price = sc.nextDouble();

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        cart.put(item, cart.getOrDefault(item, 0) + quantity);
        priceMap.put(item, price);

        System.out.println("Item added to cart successfully!");
    }

    // View all items in cart
    static void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        System.out.println("--------------------------------");
        for (Map.Entry<String, Integer> entry : cart.entrySet()) {
            String item = entry.getKey();
            int qty = entry.getValue();
            double price = priceMap.get(item);

            System.out.println("Item: " + item);
            System.out.println("Price: " + price);
            System.out.println("Quantity: " + qty);
            System.out.println("--------------------------------");
        }
    }

    // Update quantity of an item
    static void updateItem() {
        sc.nextLine();

        System.out.print("Enter item name to update: ");
        String item = sc.nextLine();

        if (!cart.containsKey(item)) {
            System.out.println("Item not found in cart!");
            return;
        }

        System.out.print("Enter new quantity: ");
        int quantity = sc.nextInt();

        cart.put(item, quantity);
        System.out.println("Item quantity updated successfully!");
    }

    // Remove item from cart
    static void removeItem() {
        sc.nextLine();

        System.out.print("Enter item name to remove: ");
        String item = sc.nextLine();

        if (cart.remove(item) != null) {
            priceMap.remove(item);
            System.out.println("Item removed from cart!");
        } else {
            System.out.println("Item not found!");
        }
    }

    // Calculate total price
    static void calculateTotal() {
        double total = 0;

        for (String item : cart.keySet()) {
            total += cart.get(item) * priceMap.get(item);
        }

        System.out.println("Total amount to pay: ₹" + total);
    }
}
