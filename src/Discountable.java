public interface Discountable {
    double getDiscountRate();

    default double getDiscountAmount(double price) {
        return price * getDiscountRate();
    }
}