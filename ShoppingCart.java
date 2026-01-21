
import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {

    private List<CartItem> cartItems = new ArrayList<>();

    public void addProduct(Product product, int quantity) {

        if (quantity > product.getStock()) {
            System.out.println("Not enough stock available.");
            return;
        }

        for (CartItem item : cartItems) {
            if (item.getProduct().getName().equals(product.getName())) {
                item.increaseQuantity(quantity);
                product.reduceStock(quantity);
                System.out.println("Product quantity updated in cart.");
                return;
            }
        }

        cartItems.add(new CartItem(product, quantity));
        product.reduceStock(quantity);
        System.out.println("Product added to cart.");
    }

    public void removeProduct(String productName) {
        for (CartItem item : cartItems) {
            if (item.getProduct().getName().equals(productName)) {
                item.getProduct().increaseStock(item.getQuantity());
                cartItems.remove(item);
                System.out.println("Product removed from cart.");
                return;
            }
        }
        System.out.println(" Product not found in cart.");
    }

    public void showCart() {
        double subtotal = 0;

        System.out.println("\n Cart Details:");
        for (CartItem item : cartItems) {
            System.out.println(
                item.getProduct().getName() + " | Qty: " +
                item.getQuantity() + " | Price: ₹" +
                item.getTotalPrice()
            );
            subtotal += item.getTotalPrice();
        }

        double tax = subtotal * 0.05;
        double total = subtotal + tax;

        System.out.println("----------------------");
        System.out.println("Subtotal: ₹" + subtotal);
        System.out.println("Tax (5%): ₹" + tax);
        System.out.println("Final Amount: ₹" + total);
    }
}

