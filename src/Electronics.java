public class Electronics extends Product implements Discountable {
    public Electronics(int id, String name, double price, int stock) {
        super(id, name, price, stock);
    }

    @Override
    public double getPrice() {
        return getBasePrice() + (getBasePrice() * 0.05); // 5% handling charge
    }

    @Override
    public double getDiscountRate() {
        return 0.10; // 10% discount
    }

    @Override
    public String getCategory() {
        return "Electronics";
    }
}