public abstract class Product {
    private int id;
    private String name;
    private double basePrice;
    private int stock;

    public Product(int id, String name, double basePrice, int stock) {
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
        this.stock = stock;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getBasePrice() { return basePrice; }
    public int getStock() { return stock; }

    public void reduceStock(int quantity) {
        stock -= quantity;
    }

    // Subclasses override this method to apply their own pricing rules.
    public abstract double getPrice();

    public abstract String getCategory();
}