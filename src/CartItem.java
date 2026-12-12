public class CartItem {
    private Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }

    public double getSubtotal() {
        return product.getPrice() * quantity;
    }

    public double getDiscount() {
        if (product instanceof Discountable) {
            Discountable item = (Discountable) product;
            return item.getDiscountAmount(getSubtotal());
        }
        return 0;
    }

    public double getFinalTotal() {
        return getSubtotal() - getDiscount();
    }

    public void increaseQuantity(int amount) {
        quantity += amount;
    }
}