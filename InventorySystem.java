import java.util.*;

class Product {
    private int id;
    private String name;
    private int quantity;
    private double price;

    public Product(int id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void addStock(int qty) {
        quantity += qty;
    }

    public void removeStock(int qty) {
        if (qty <= quantity) {
            quantity -= qty;
        } else {
            System.out.println("Not enough stock available.");
        }
    }

    public void display() {
        System.out.println(id + " | " + name + " | Qty: " + quantity + " | Price: " + price);
    }
}

class ProductNotFoundException extends Exception {
    public ProductNotFoundException(String message) {
        super(message);
    }
}

class Inventory<T extends Product> {

    private List<T> products;

    public Inventory() {
        products = new ArrayList<>();
    }

    public void addProduct(T product) {
        products.add(product);
        System.out.println("Product added successfully.");
    }

    public void addStock(int id, int qty) throws ProductNotFoundException {

        for (T product : products) {
            if (product.getId() == id) {
                product.addStock(qty);
                System.out.println("Stock added successfully.");
                return;
            }
        }

        throw new ProductNotFoundException("Product ID not found.");
    }

    public void removeStock(int id, int qty) throws ProductNotFoundException {

        for (T product : products) {
            if (product.getId() == id) {
                product.removeStock(qty);
                System.out.println("Stock removed successfully.");
                return;
            }
        }

        throw new ProductNotFoundException("Product ID not found.");
    }

    public void displayProducts() {

        if (products.isEmpty()) {
            System.out.println("No products in inventory.");
            return;
        }

        System.out.println("\nID | Name | Quantity | Price");

        for (T product : products) {
            product.display();
        }
    }
}

public class InventorySystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Inventory<Product> inventory = new Inventory<>();

        while (true) {

            System.out.println("\nInventory Menu");
            System.out.println("1. Add Product");
            System.out.println("2. Display Products");
            System.out.println("3. Add Stock");
            System.out.println("4. Remove Stock");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            try {

                if (choice == 1) {

                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    inventory.addProduct(new Product(id, name, qty, price));

                }
                else if (choice == 2) {

                    inventory.displayProducts();

                }
                else if (choice == 3) {

                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Quantity to Add: ");
                    int qty = sc.nextInt();

                    inventory.addStock(id, qty);

                }
                else if (choice == 4) {

                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Quantity to Remove: ");
                    int qty = sc.nextInt();

                    inventory.removeStock(id, qty);

                }
                else if (choice == 5) {

                    System.out.println("Exiting Inventory System.");
                    break;

                }
                else {

                    System.out.println("Invalid choice.");

                }

            } catch (ProductNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }

        }

        sc.close();
    }
}