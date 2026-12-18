import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class ECommerceApp {

    private static final Scanner scanner = new Scanner(System.in);

    private static final ArrayList<Product> products = new ArrayList<>();
    private static final ArrayList<CartItem> cart = new ArrayList<>();

    private static final String ORDER_FILE = "orders.txt";

    private static class CartItem {
        private Product product;
        private int quantity;

        public CartItem(Product product, int quantity) {
            this.product = product;
            this.quantity = quantity;
        }

        public Product getProduct() {
            return product;
        }

        public int getQuantity() {
            return quantity;
        }

        public void increaseQuantity() {
            quantity++;
        }

        public void decreaseQuantity() {
            quantity--;
        }

        public double getSubtotal() {
            return product.getPrice() * quantity;
        }
    }

    public static void main(String[] args) {

        initializeProducts();

        boolean running = true;

        while (running) {

            displayMenu();

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    viewProducts();
                    break;

                case 2:
                    addToCart();
                    break;

                case 3:
                    removeFromCart();
                    break;

                case 4:
                    viewCart();
                    break;

                case 5:
                    checkout();
                    break;

                case 6:
                    viewOrderHistory();
                    break;

                case 7:
                    running = false;
                    System.out.println("Thank you for shopping. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1 to 7.");
            }
        }

        scanner.close();
    }

    private static void initializeProducts() {

        products.add(new Product(101, "Laptop", 55000.00));
        products.add(new Product(102, "Headphones", 1500.00));
        products.add(new Product(103, "Keyboard", 800.00));
        products.add(new Product(104, "Mouse", 500.00));
        products.add(new Product(105, "Monitor", 12000.00));
    }

    private static void displayMenu() {

        System.out.println("\n========== MINI E-COMMERCE STORE ==========");
        System.out.println("1. View Products");
        System.out.println("2. Add Product to Cart");
        System.out.println("3. Remove Product from Cart");
        System.out.println("4. View Shopping Cart");
        System.out.println("5. Checkout and Generate Bill");
        System.out.println("6. View Order History");
        System.out.println("7. Exit");
        System.out.println("===========================================");
    }

    private static void viewProducts() {

        System.out.println("\n--------------- AVAILABLE PRODUCTS ---------------");

        for (Product product : products) {
            System.out.println(product);
        }
    }

    private static void addToCart() {

        viewProducts();

        int productId = readInt("Enter the Product ID to add: ");

        Product selectedProduct = findProductById(productId);

        if (selectedProduct == null) {
            System.out.println("Product not found. Please enter a valid Product ID.");
            return;
        }

        CartItem existingItem = findCartItem(productId);

        if (existingItem != null) {
            existingItem.increaseQuantity();
        } else {
            cart.add(new CartItem(selectedProduct, 1));
        }

        System.out.println(selectedProduct.getName() + " added to your cart.");
    }

    private static void removeFromCart() {

        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        viewCart();

        int productId = readInt("Enter the Product ID to remove: ");

        CartItem item = findCartItem(productId);

        if (item == null) {
            System.out.println("This product is not present in your cart.");
            return;
        }

        item.decreaseQuantity();

        if (item.getQuantity() == 0) {
            cart.remove(item);
            System.out.println("Product removed completely from your cart.");
        } else {
            System.out.println("One quantity of " + item.getProduct().getName() + " removed.");
        }
    }

    private static void viewCart() {

        if (cart.isEmpty()) {
            System.out.println("\nYour shopping cart is empty.");
            return;
        }

        System.out.println("\n---------------- YOUR SHOPPING CART ----------------");

        System.out.printf("%-12s %-15s %-10s %-10s %-12s%n",
                "Product ID", "Product", "Price", "Quantity", "Subtotal");

        for (CartItem item : cart) {

            Product product = item.getProduct();

            System.out.printf("%-12d %-15s Rs.%-7.2f %-10d Rs.%-10.2f%n",
                    product.getId(),
                    product.getName(),
                    product.getPrice(),
                    item.getQuantity(),
                    item.getSubtotal());
        }

        System.out.printf("Total Amount: Rs. %.2f%n", calculateTotal());
    }

    private static double calculateTotal() {

        double total = 0.0;

        for (CartItem item : cart) {
            total = total + item.getSubtotal();
        }

        return total;
    }

    private static void checkout() {

        if (cart.isEmpty()) {
            System.out.println("Your cart is empty. Add products before checkout.");
            return;
        }

        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        String orderDate = now.format(formatter);

        System.out.println("\n==================== YOUR BILL ====================");

        System.out.println("Order Date: " + orderDate);

        System.out.printf("%-15s %-10s %-12s %-12s%n",
                "Product", "Quantity", "Price", "Subtotal");

        for (CartItem item : cart) {

            Product product = item.getProduct();

            System.out.printf("%-15s %-10d Rs.%-9.2f Rs.%-9.2f%n",
                    product.getName(),
                    item.getQuantity(),
                    product.getPrice(),
                    item.getSubtotal());
        }

        double total = calculateTotal();

        System.out.printf("----------------------------------------------------%n");

        System.out.printf("Grand Total: Rs. %.2f%n", total);

        System.out.println("====================================================");

        boolean saved = saveOrderToFile(orderDate, total);

        if (saved) {

            System.out.println("Order saved successfully in " + ORDER_FILE + ".");

            cart.clear();

            System.out.println("Checkout completed. Your cart is now empty.");

        } else {

            System.out.println("Order could not be saved. Your cart has been kept unchanged.");
        }
    }

    private static boolean saveOrderToFile(String orderDate, double total) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ORDER_FILE, true))) {

            writer.write("====================================================");
            writer.newLine();

            writer.write("Order Date: " + orderDate);
            writer.newLine();

            for (CartItem item : cart) {

                Product product = item.getProduct();

                String orderLine = String.format(
                        "Product: %s | Quantity: %d | Price: Rs. %.2f | Subtotal: Rs. %.2f",
                        product.getName(),
                        item.getQuantity(),
                        product.getPrice(),
                        item.getSubtotal());

                writer.write(orderLine);
                writer.newLine();
            }

            writer.write(String.format("Grand Total: Rs. %.2f", total));
            writer.newLine();

            writer.write("====================================================");
            writer.newLine();
            writer.newLine();

            return true;

        } catch (IOException e) {

            System.out.println("Error while saving order: " + e.getMessage());

            return false;
        }
    }

    private static void viewOrderHistory() {

        System.out.println("\n==================== ORDER HISTORY ====================");

        try (BufferedReader reader = new BufferedReader(new FileReader(ORDER_FILE))) {

            String line;

            boolean hasOrders = false;

            while ((line = reader.readLine()) != null) {

                System.out.println(line);

                hasOrders = true;
            }

            if (!hasOrders) {
                System.out.println("No orders found in the history.");
            }

        } catch (FileNotFoundException e) {

            System.out.println("No order history found yet. Place your first order!");

        } catch (IOException e) {

            System.out.println("Error while reading order history: " + e.getMessage());
        }
    }

    private static Product findProductById(int productId) {

        for (Product product : products) {

            if (product.getId() == productId) {

                return product;
            }
        }

        return null;
    }

    private static CartItem findCartItem(int productId) {

        for (CartItem item : cart) {

            if (item.getProduct().getId() == productId) {

                return item;
            }
        }

        return null;
    }

    private static int readInt(String prompt) {

        while (true) {

            System.out.print(prompt);

            String input = scanner.nextLine();

            try {

                return Integer.parseInt(input);

            } catch (NumberFormatException e) {

                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }
}
