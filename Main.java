
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Product p1 = new Product("Laptop", 50000, 5);
        Product p2 = new Product("Mouse", 500, 10);
        Product p3 = new Product("Keyboard", 1500, 7);

        ShoppingCart cart = new ShoppingCart();

        while (true) {
            System.out.println("\n==== Shopping Cart Menu ====");
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. View Cart");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Products Available:");
                    System.out.println("1. Laptop");
                    System.out.println("2. Mouse");
                    System.out.println("3. Keyboard");
                    System.out.print("Select product: ");
                    int productChoice = sc.nextInt();

                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();

                    if (productChoice == 1)
                        cart.addProduct(p1, qty);
                    else if (productChoice == 2)
                        cart.addProduct(p2, qty);
                    else if (productChoice == 3)
                        cart.addProduct(p3, qty);
                    else
                        System.out.println("Invalid product!");
                    break;

                case 2:
                    System.out.print("Enter product name to remove: ");
                    sc.nextLine();
                    String name = sc.nextLine();
                    cart.removeProduct(name);
                    break;

                case 3:
                    cart.showCart();
                    break;

                case 4:
                    System.out.println("Thank you for shopping!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
