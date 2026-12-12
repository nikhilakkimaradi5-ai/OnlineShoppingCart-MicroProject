import java.util.ArrayList;

public class ShoppingCart {
    private ArrayList<CartItem> items = new ArrayList<>();

    public void addProduct(Product product, int quantity) throws StockException {
        if (quantity <= 0) {
            throw new StockException("Quantity must be greater than zero.");
        }
        if (quantity > product.getStock()) {
            throw new StockException("Not enough stock for " + product.getName()
                    + ". Available stock: " + product.getStock());
        }

        for (CartItem item : items) {
            if (item.getProduct().getId() == product.getId()) {
                if (item.getQuantity() + quantity > product.getStock()) {
                    throw new StockException("Requested quantity exceeds available stock.");
                }
                item.increaseQuantity(quantity);
                return;
            }
        }
        items.add(new CartItem(product, quantity));
    }

    public double getTotal() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getFinalTotal();
        }
        return total;
    }

    public void displayCart() {
        if (items.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        System.out.println("\n---------------- YOUR CART ----------------");
        System.out.printf("%-18s %8s %12s %12s%n",
                "Product", "Qty", "Discount", "Final");
        for (CartItem item : items) {
            System.out.printf("%-18s %8d %12.2f %12.2f%n",
                    item.getProduct().getName(),
                    item.getQuantity(),
                    item.getDiscount(),
                    item.getFinalTotal());
        }
        System.out.printf("Total amount: Rs. %.2f%n", getTotal());
    }

    public void checkout(double payment) throws PaymentException, StockException {
        if (items.isEmpty()) {
            throw new PaymentException("Cannot checkout an empty cart.");
        }
        if (payment <= 0) {
            throw new PaymentException("Payment must be greater than zero.");
        }
        double total = getTotal();
        if (payment < total) {
            throw new PaymentException(String.format(
                    "Insufficient payment. You need Rs. %.2f more.", total - payment));
        }

        // Final stock check, then update stock only after payment is valid.
        for (CartItem item : items) {
            if (item.getQuantity() > item.getProduct().getStock()) {
                throw new StockException("Stock changed for " + item.getProduct().getName());
            }
        }
        for (CartItem item : items) {
            item.getProduct().reduceStock(item.getQuantity());
        }

        System.out.println("\nPayment successful!");
        System.out.printf("Amount paid: Rs. %.2f%n", payment);
        System.out.printf("Change: Rs. %.2f%n", payment - total);
        System.out.println("Thank you for shopping with us!");
        items.clear();
    }
}