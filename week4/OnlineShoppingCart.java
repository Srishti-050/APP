import java.util.ArrayList;

public class OnlineShoppingCart {

    // Product class
    static class Product {
        private String name;
        private double price;
        private int stock;

        public Product(String name, double price, int stock) {
            this.name = name;
            this.price = price;
            this.stock = stock;
        }

        // Getters and setters
        public String getName() { return name; }
        public double getPrice() { return price; }
        public int getStock() { return stock; }
        public void setStock(int stock) { this.stock = stock; }
    }

    // CartItem class
    static class CartItem {
        private Product product;
        private int quantity;

        public CartItem(Product product, int quantity) {
            this.product = product;
            this.quantity = quantity;
        }

        public Product getProduct() { return product; }
        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }

        public double getItemTotal() {
            return product.getPrice() * quantity;
        }
    }

    // ShoppingCart class
    static class ShoppingCart {
        private ArrayList<CartItem> items = new ArrayList<>();

        public void addItem(Product product, int quantity) {
            if (quantity <= 0) {
                System.out.println("Invalid quantity!");
                return;
            }
            if (quantity > product.getStock()) {
                System.out.println("Not enough stock for product: " + product.getName());
                return;
            }

            // Reduce product stock
            product.setStock(product.getStock() - quantity);

            // Check if product already in cart
            for (CartItem item : items) {
                if (item.getProduct() == product) {
                    item.setQuantity(item.getQuantity() + quantity);
                    return;
                }
            }

            // Add new item
            items.add(new CartItem(product, quantity));
        }

        public void removeItem(Product product) {
            CartItem toRemove = null;
            for (CartItem item : items) {
                if (item.getProduct() == product) {
                    // Restore stock
                    product.setStock(product.getStock() + item.getQuantity());
                    toRemove = item;
                    break;
                }
            }
            if (toRemove != null) {
                items.remove(toRemove);
            }
        }

        public double calculateTotal() {
            double total = 0;
            for (CartItem item : items) {
                total += item.getItemTotal();
            }
            // Apply 10% discount if total > 500
            if (total > 500) {
                total *= 0.9;
            }
            return total;
        }

        public void displayCart() {
            System.out.println("Shopping Cart:");
            for (CartItem item : items) {
                System.out.println(item.getProduct().getName() + " x " + item.getQuantity() +
                        " = " + item.getItemTotal());
            }
            System.out.println("Total Amount: " + calculateTotal());
            System.out.println("------------------------");
        }
    }

    // User class with ShoppingCart (Composition)
    static class User {
        private String name;
        private ShoppingCart cart;

        public User(String name) {
            this.name = name;
            this.cart = new ShoppingCart();
        }

        public ShoppingCart getCart() {
            return cart;
        }
    }

    public static void main(String[] args) {
        // Create products
        Product p1 = new Product("Laptop", 400, 5);
        Product p2 = new Product("Headphones", 50, 10);
        Product p3 = new Product("Smartphone", 300, 3);

        // Create user
        User user = new User("Srishti");

        // Add items to cart
        user.getCart().addItem(p1, 1);
        user.getCart().addItem(p2, 2);
        user.getCart().addItem(p3, 1);

        // Display cart
        user.getCart().displayCart();

        // Remove an item
        user.getCart().removeItem(p2);
        user.getCart().displayCart();
    }
}
