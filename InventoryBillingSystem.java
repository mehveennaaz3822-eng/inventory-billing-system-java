import java.util.*;

class Product {
    int id;
    String name;
    double price;
    int stock;

    Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }
}

public class InventoryBillingSystem {

    static Scanner sc = new Scanner(System.in);
    static Map<Integer, Product> inventory = new HashMap<>();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n========= INVENTORY BILLING SYSTEM =========");
            System.out.println("1. Add Product");
            System.out.println("2. Update Stock");
            System.out.println("3. View Inventory");
            System.out.println("4. Generate Bill");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    updateStock();
                    break;
                case 3:
                    viewInventory();
                    break;
                case 4:
                    generateBill();
                    break;
                case 5:
                    System.out.println("System Closed.");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void addProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        sc.nextLine();
        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Stock Quantity: ");
        int stock = sc.nextInt();

        inventory.put(id, new Product(id, name, price, stock));
        System.out.println("Product added successfully.");
    }

    static void updateStock() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (inventory.containsKey(id)) {
            System.out.print("Enter new stock quantity: ");
            int stock = sc.nextInt();
            inventory.get(id).stock = stock;
            System.out.println("Stock updated successfully.");
        } else {
            System.out.println("Product not found.");
        }
    }

    static void viewInventory() {
        System.out.println("\nID\tName\t\tPrice\tStock");
        System.out.println("----------------------------------------");

        for (Product p : inventory.values()) {
            System.out.println(p.id + "\t" + p.name + "\t\t" + p.price + "\t" + p.stock);
        }
    }

    static void generateBill() {
        double total = 0;
        List<String> bill = new ArrayList<>();

        while (true) {
            System.out.print("Enter Product ID (0 to finish): ");
            int id = sc.nextInt();

            if (id == 0)
                break;

            if (inventory.containsKey(id)) {
                Product p = inventory.get(id);

                System.out.print("Enter quantity: ");
                int qty = sc.nextInt();

                if (qty <= p.stock) {
                    double cost = qty * p.price;
                    total += cost;
                    p.stock -= qty;
                    bill.add(p.name + " x " + qty + " = " + cost);
                } else {
                    System.out.println("Not enough stock.");
                }
            } else {
                System.out.println("Product not found.");
            }
        }

        System.out.println("\n============= BILL =============");
        for (String item : bill) {
            System.out.println(item);
        }
        System.out.println("--------------------------------");
        System.out.println("Total Amount: " + total);
    }
}
