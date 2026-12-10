
import java.util.*;

class Product {
    int id;
    String name;
    int quantity;
    double price;

    Product(int id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public String toString() {
        return id + " | " + name + " | " +
               quantity + " | Rs." + price;
    }
}

public class InventoryManager {

    static ArrayList<Product> products = new ArrayList<>();

    static void addProduct(Scanner sc) {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        products.add(new Product(id, name, quantity, price));
        System.out.println("Product added successfully!");
    }

    static void updateProduct(Scanner sc) {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        for (Product p : products) {
            if (p.id == id) {
                System.out.print("Enter New Quantity: ");
                p.quantity = sc.nextInt();

                System.out.print("Enter New Price: ");
                p.price = sc.nextDouble();

                System.out.println("Product updated!");
                return;
            }
        }

        System.out.println("Product not found!");
    }

    static void deleteProduct(Scanner sc) {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        boolean removed = products.removeIf(p -> p.id == id);

        System.out.println(removed ?
                "Product deleted!" : "Product not found!");
    }

    static void searchProduct(Scanner sc) {
        sc.nextLine();
        System.out.print("Enter product name: ");
        String name = sc.nextLine();

        products.stream()
            .filter(p -> p.name.toLowerCase()
                    .contains(name.toLowerCase()))
            .forEach(System.out::println);
    }

    static void displayProducts() {
        System.out.println("\nID | Name | Quantity | Price");

        for (Product p : products) {
            System.out.println(p);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- INVENTORY MANAGER ---");
            System.out.println("1. Add Product");
            System.out.println("2. Update Product");
            System.out.println("3. Delete Product");
            System.out.println("4. Search Product");
            System.out.println("5. Sort by Price");
            System.out.println("6. Sort by Quantity");
            System.out.println("7. Display Products");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addProduct(sc);
                    break;

                case 2:
                    updateProduct(sc);
                    break;

                case 3:
                    deleteProduct(sc);
                    break;

                case 4:
                    searchProduct(sc);
                    break;

                case 5:
                    products.sort(
                        Comparator.comparingDouble(p -> p.price)
                    );
                    displayProducts();
                    break;

                case 6:
                    products.sort(
                        Comparator.comparingInt(p -> p.quantity)
                    );
                    displayProducts();
                    break;

                case 7:
                    displayProducts();
                    break;

                case 8:
                    System.out.println("Exiting Inventory Manager...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}
