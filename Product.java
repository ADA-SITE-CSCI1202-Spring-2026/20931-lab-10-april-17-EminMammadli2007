import java.util.*;
import java.util.function.Predicate;

public class Product {
    String name;
    double price;
    boolean inStock;

    // Constructor
    public Product(String name, double price, boolean inStock) {
        this.name = name;
        this.price = price;
        this.inStock = inStock;
    }

    @Override
    public String toString() {
        return name + " - $" + price + " - " + (inStock ? "In stock" : "Out of stock");
    }




    public static void main(String[] args) {

        List<Product> products = new ArrayList<>();

        products.add(new Product("Laptop", 800, true));
        products.add(new Product("Mouse", 25, true));
        products.add(new Product("Keyboard", 45, false));
        products.add(new Product("Headphones", 40, true));
        products.add(new Product("Monitor", 150, true));

        Predicate<Product> isAffordable =
                p -> p.price < 50 && p.inStock;

        products.removeIf(isAffordable.negate());

        products.forEach(System.out::println);
    }
}