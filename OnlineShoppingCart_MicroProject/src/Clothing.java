public class Clothing extends Product implements Discountable {
    public Clothing(int id, String name, double price, int stock) {
        super(id, name, price, stock);
    }

    @Override
    public double getPrice() {
        return getBasePrice(); // no extra charge
    }

    @Override
    public double getDiscountRate() {
        return 0.15; // 15% discount
    }

    @Override
    public String getCategory() {
        return "Clothing";
    }
}