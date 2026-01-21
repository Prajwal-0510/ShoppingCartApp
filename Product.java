
public class Product {

    // Product name
    private String name;

    // Price of one unit
    private double price;

    // Available stock
    private int stock;

    // Constructor to initialize product details
    public Product(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    // Reduce stock when item added to cart
    public void reduceStock(int quantity) {
        this.stock -= quantity;
    }

    // Increase stock when item removed from cart
    public void increaseStock(int quantity) {
        this.stock += quantity;
    }
}
