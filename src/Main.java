import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Product> products = new ArrayList<>();

        products.add(new Electronics(101, "Headphones", 2000, 5));
        products.add(new Electronics(102, "Keyboard", 1500, 4));
        products.add(new Clothing(201, "T-Shirt", 800, 10));
        products.add(new Clothing(202, "Jeans", 1800, 6));

        ShoppingCart cart = new ShoppingCart();
        int choice;

        do {
            System.out.println("\n========== ONLINE SHOPPING CART ==========");
            System.out.println("1. View products");
            System.out.println("2. Add product to cart");
            System.out.println("3. View cart");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Enter a valid number: ");
                sc.next();
            }
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\nID   Product          Category       Price       Stock");
                    for (Product p : products) {
                        System.out.printf("%-5d%-17s%-15sRs. %-9.2f%d%n",
                                p.getId(), p.getName(), p.getCategory(),
                                p.getPrice(), p.getStock());
                    }
                    System.out.println("Note: Applicable discounts are shown in the cart.");
                    break;

                case 2:
                    System.out.print("Enter product ID: ");
                    int id = readInt(sc);
                    Product selected = null;
                    for (Product p : products) {
                        if (p.getId() == id) {
                            selected = p;
                            break;
                        }
                    }
                    if (selected == null) {
                        System.out.println("Product ID not found.");
                        break;
                    }
                    System.out.print("Enter quantity: ");
                    int qty = readInt(sc);
                    try {
                        cart.addProduct(selected, qty);
                        System.out.println("Product added to cart.");
                    } catch (StockException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 3:
                    cart.displayCart();
                    break;

                case 4:
                    cart.displayCart();
                    if (cart.getTotal() > 0) {
                        System.out.print("Enter payment amount (Rs.): ");
                        double payment = readDouble(sc);
                        try {
                            cart.checkout(payment);
                        } catch (PaymentException | StockException e) {
                            System.out.println("Checkout failed: " + e.getMessage());
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting. Visit again!");
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1 to 5.");
            }
        } while (choice != 5);

        sc.close();
    }

    private static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a whole number: ");
            sc.next();
        }
        return sc.nextInt();
    }

    private static double readDouble(Scanner sc) {
        while (!sc.hasNextDouble()) {
            System.out.print("Please enter a valid amount: ");
            sc.next();
        }
        return sc.nextDouble();
    }
}