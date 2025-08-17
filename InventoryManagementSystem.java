import java.util.*;

class Item {
    int id;
    String name;
    int quantity;
    double price;

    Item(int id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public String toString() {
        return "ID: " + id + " | " + name + " | Qty: " + quantity + " | Price: " + price;
    }
}

public class InventoryManagementSystem {
    private static List<Item> inventory = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // ✅ Default items
        inventory.add(new Item(1, "Laptop", 10, 55000.0));
        inventory.add(new Item(2, "Smartphone", 20, 25000.0));
        inventory.add(new Item(3, "Headphones", 30, 1500.0));
        inventory.add(new Item(4, "Keyboard", 15, 800.0));

        int choice;
        do {
            System.out.println("\n=== Inventory Management System ===");
            System.out.println("1. Add/Update Item");
            System.out.println("2. View Items");
            System.out.println("3. Update Item (manual)");
            System.out.println("4. Delete Item");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> addOrUpdateItem();
                case 2 -> viewItems();
                case 3 -> updateItem();
                case 4 -> deleteItem();
                case 5 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 5);
    }

    // ✅ Add or update item if already exists
    private static void addOrUpdateItem() {
        System.out.print("Enter Item ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Item Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();
        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        for (Item item : inventory) {
            if (item.id == id) {
                // Item already exists → update instead of adding duplicate
                item.quantity += quantity; // add to existing quantity
                item.price = price;       // update latest price
                System.out.println("Item already exists. Updated quantity and price!");
                return;
            }
        }

        // If not found → add new
        inventory.add(new Item(id, name, quantity, price));
        System.out.println("New item added successfully!");
    }

    private static void viewItems() {
        if (inventory.isEmpty()) {
            System.out.println("No items in inventory!");
        } else {
            System.out.println("\n--- Inventory Items ---");
            for (Item item : inventory) {
                System.out.println(item);
            }
        }
    }

    private static void updateItem() {
        System.out.print("Enter Item ID to update: ");
        int id = sc.nextInt();
        for (Item item : inventory) {
            if (item.id == id) {
                System.out.print("Enter new quantity: ");
                item.quantity = sc.nextInt();
                System.out.print("Enter new price: ");
                item.price = sc.nextDouble();
                System.out.println("Item updated successfully!");
                return;
            }
        }
        System.out.println("Item not found!");
    }

    private static void deleteItem() {
        System.out.print("Enter Item ID to delete: ");
        int id = sc.nextInt();
        Iterator<Item> it = inventory.iterator();
        while (it.hasNext()) {
            if (it.next().id == id) {
                it.remove();
                System.out.println("Item deleted successfully!");
                return;
            }
        }
        System.out.println("Item not found!");
    }
}
